package dev.tr7zw.entityculling;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

import com.logisticscraft.occlusionculling.OcclusionCullingInstance;
import com.logisticscraft.occlusionculling.util.Vec3d;

import dev.tr7zw.entityculling.access.Cullable;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.chunk.Chunk;

public class CullTask implements Runnable {

	public boolean requestCull = false;

	private final OcclusionCullingInstance culling;
	private final Minecraft client = Minecraft.getMinecraft();
	private final int sleepDelay = EntityCullingModBase.instance.config.sleepDelay;
	private final int hitboxLimit = EntityCullingModBase.instance.config.hitboxLimit;
	private final Set<String> unCullable;
	public long lastTime = 0;

	// reused preallocated vars
	private Vec3d lastPos = new Vec3d(0, 0, 0);
	private Vec3d aabbMin = new Vec3d(0, 0, 0);
	private Vec3d aabbMax = new Vec3d(0, 0, 0);

	public CullTask(OcclusionCullingInstance culling, Set<String> unCullable) {
		this.culling = culling;
		this.unCullable = unCullable;
	}

	@Override
	public void run() {
		while (client != null) {
			try {
				Thread.sleep(sleepDelay);

				if (EntityCullingModBase.enabled && client.theWorld != null && client.thePlayer != null
						&& client.thePlayer.ticksExisted > 10 && client.getRenderViewEntity() != null) {
					Vec3 cameraMC = EntityCullingModBase.instance.config.debugMode
							? client.thePlayer.getPositionEyes(0)
							: getCameraPos();

					if (requestCull || !(cameraMC.xCoord == lastPos.x && cameraMC.yCoord == lastPos.y
							&& cameraMC.zCoord == lastPos.z)) {
						long start = System.currentTimeMillis();
						requestCull = false;
						lastPos.set(cameraMC.xCoord, cameraMC.yCoord, cameraMC.zCoord);
						Vec3d camera = lastPos;
						culling.resetCache();
						boolean noCulling = client.thePlayer.isSpectator()
								|| client.gameSettings.thirdPersonView != 0;

						processTileEntities(camera, noCulling);

						processEntities(camera, noCulling);

						lastTime = (System.currentTimeMillis() - start);
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		System.out.println("Shutting down culling task!");
	}

	private void processTileEntities(Vec3d camera, boolean noCulling) {
		Iterator<TileEntity> iterator = client.theWorld.loadedTileEntityList.iterator();
		TileEntity entry;
		while (iterator.hasNext()) {
			try {
				entry = iterator.next();
			} catch (NullPointerException | ConcurrentModificationException ex) {
				break;
			}
			if (unCullable.contains(entry.getBlockType().getUnlocalizedName())) {
				continue;
			}
			Cullable cullable = (Cullable) entry;
			if (!cullable.isForcedVisible()) {
				if (noCulling) {
					cullable.setCulled(false);
					continue;
				}
				BlockPos pos = entry.getPos();
				if (pos.distanceSq(camera.x, camera.y, camera.z) < 64 * 64) {
					aabbMin.set(pos.getX(), pos.getY(), pos.getZ());
					aabbMax.set(pos.getX() + 1d, pos.getY() + 1d, pos.getZ() + 1d);
					boolean visible = culling.isAABBVisible(aabbMin, aabbMax, camera);
					cullable.setCulled(!visible);
				}
			}
		}
	}

	private void processEntities(Vec3d camera, boolean noCulling) {
		Entity entity = null;
		Iterator<Entity> iterable = client.theWorld.getLoadedEntityList().iterator();
		while (iterable.hasNext()) {
			try {
				entity = iterable.next();
			} catch (NullPointerException | ConcurrentModificationException ex) {
				break;
			}
			if (entity == null || !(entity instanceof Cullable)) {
				continue;
			}
			Cullable cullable = (Cullable) entity;
			if (!cullable.isForcedVisible()) {
				if (noCulling || isSkippableArmorstand(entity)
						|| entity.getPositionVector().squareDistanceTo(getCameraPos()) > EntityCullingModBase.instance.config.tracingDistance
						* EntityCullingModBase.instance.config.tracingDistance) {
					cullable.setCulled(false);
					continue;
				}
				AxisAlignedBB boundingBox = entity.getEntityBoundingBox();
				if (boundingBox.maxX - boundingBox.minX > hitboxLimit
						|| boundingBox.maxY - boundingBox.minY > hitboxLimit
						|| boundingBox.maxZ - boundingBox.minZ > hitboxLimit) {
					cullable.setCulled(false);
					continue;
				}
				aabbMin.set(boundingBox.minX, boundingBox.minY, boundingBox.minZ);
				aabbMax.set(boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ);
				boolean visible = culling.isAABBVisible(aabbMin, aabbMax, camera);
				cullable.setCulled(!visible);
			}
		}
	}

	private Vec3 getCameraPos() {
		return client.getRenderViewEntity().getPositionEyes(0);
	}

	private boolean isSkippableArmorstand(Entity entity) {
		return EntityCullingModBase.instance.config.skipMarkerArmorStands
				&& entity instanceof EntityArmorStand && ((EntityArmorStand) entity).hasMarker();
	}
}
