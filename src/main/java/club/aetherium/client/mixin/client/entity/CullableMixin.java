package club.aetherium.client.mixin.client.entity;

import org.spongepowered.asm.mixin.Mixin;

import club.aetherium.api.util.culling.EntityCullingModBase;
import club.aetherium.api.util.culling.access.Cullable;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;

@Mixin(value = { Entity.class, TileEntity.class })
public class CullableMixin implements Cullable {

	private long lasttime = 0;
	private boolean culled = false;
	private boolean outOfCamera = false;
	
	@Override
	public void setTimeout() {
		lasttime = System.currentTimeMillis() + 1000;
	}

	@Override
	public boolean isForcedVisible() {
		return lasttime > System.currentTimeMillis();
	}

	@Override
	public void setCulled(boolean value) {
		this.culled = value;
		if(!value) {
			setTimeout();
		}
	}

	@Override
	public boolean isCulled() {
		if(!EntityCullingModBase.enabled)return false;
		return culled;
	}

    @Override
    public void setOutOfCamera(boolean value) {
        this.outOfCamera = value;
    }

    @Override
    public boolean isOutOfCamera() {
        if(!EntityCullingModBase.enabled)return false;
        return outOfCamera;
    }

}
