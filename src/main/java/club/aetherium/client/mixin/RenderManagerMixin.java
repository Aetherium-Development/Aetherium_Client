package club.aetherium.client.mixin;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.misc.FreelookModule;
import dev.tr7zw.entityculling.EntityCullingModBase;
import dev.tr7zw.entityculling.access.Cullable;
import dev.tr7zw.entityculling.access.EntityRendererInter;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@Mixin(RenderManager.class)
public abstract class RenderManagerMixin {
    @Shadow public World worldObj;

    @Shadow public GameSettings options;

    @Shadow public Entity livingPlayer;

    @Shadow public Entity pointedEntity;

    @Shadow private FontRenderer textRenderer;

    @Shadow public float playerViewX;

    @Shadow public float playerViewY;

    @Shadow public double viewerPosX;

    @Shadow public double viewerPosY;

    @Shadow public double viewerPosZ;


    @Shadow
    public abstract <T extends Entity> Render<T> getEntityRenderObject(Entity p_getEntityRenderObject_1_);

    @Inject(at = @At("HEAD"), method = "doRenderEntity", cancellable = true)
    public void doRenderEntity(Entity entity, double p_doRenderEntity_2_, double d1, double d2,
                               float tickDelta, float p_doRenderEntity_9_, boolean p_doRenderEntity_10_, CallbackInfoReturnable<Boolean> info) {
        Cullable cullable = (Cullable) entity;
        if (!cullable.isForcedVisible() && cullable.isCulled()) {
            try {
                EntityRendererInter<Entity> entityRenderer = (EntityRendererInter) getEntityRenderObject(entity);
                if (EntityCullingModBase.instance.config.renderNametagsThroughWalls && entityRenderer.shadowShouldShowName(entity)) {
                    entityRenderer.shadowRenderNameTag(entity, p_doRenderEntity_2_, d1, d2);
                    //entityRenderer.doRender(entity, entity.posX, entity.posY, entity.posZ, tickDelta, tickDelta);
                }
                EntityCullingModBase.instance.skippedEntities++;
                info.cancel();
            } catch (Exception e) {

            }
        }
        EntityCullingModBase.instance.renderedEntities++;
        cullable.setOutOfCamera(false);
    }

    /**
     * @author refactoring
     * @reason nametag rot
     */
    @Overwrite
    public void cacheActiveRenderInfo(World worldIn, FontRenderer textRendererIn, Entity livingPlayerIn, Entity pointedEntityIn, GameSettings optionsIn, float partialTicks) {
        this.worldObj = worldIn;
        this.options = optionsIn;
        this.livingPlayer = livingPlayerIn;
        this.pointedEntity = pointedEntityIn;
        this.textRenderer = textRendererIn;
        if (livingPlayerIn instanceof EntityLivingBase && ((EntityLivingBase)livingPlayerIn).isPlayerSleeping()) {
            IBlockState iblockstate = worldIn.getBlockState(new BlockPos(livingPlayerIn));
            Block block = iblockstate.getBlock();
            if (block == Blocks.bed) {
                int i = ((EnumFacing)iblockstate.getValue(BlockBed.FACING)).getHorizontalIndex();
                this.playerViewX = 0.0F;
            }
        } else {
            this.playerViewY = AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).getCameraYaw() + (AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).getCameraYaw() - AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).getCameraYaw()) * partialTicks;
            this.playerViewX = AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).getCameraPitch() + (AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).getCameraPitch() - AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).getCameraPitch()) * partialTicks;
        }

        if (optionsIn.thirdPersonView == 2) {
            this.playerViewY += 180.0F;
        }

        this.viewerPosX = livingPlayerIn.lastTickPosX + (livingPlayerIn.posX - livingPlayerIn.lastTickPosX) * (double)partialTicks;
        this.viewerPosY = livingPlayerIn.lastTickPosY + (livingPlayerIn.posY - livingPlayerIn.lastTickPosY) * (double)partialTicks;
        this.viewerPosZ = livingPlayerIn.lastTickPosZ + (livingPlayerIn.posZ - livingPlayerIn.lastTickPosZ) * (double)partialTicks;
    }
}