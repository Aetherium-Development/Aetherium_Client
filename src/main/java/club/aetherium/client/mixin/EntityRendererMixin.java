package club.aetherium.client.mixin;

import club.aetherium.api.event.PlayerEvent;
import club.aetherium.api.util.impl.render.shader.MotionBlurShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Render2D;
import club.aetherium.client.modules.general.FreelookModule;
import club.aetherium.client.modules.player.MinimalBobbingModule;
import club.aetherium.client.modules.player.MotionBlurModule;
import club.aetherium.client.modules.player.NoHurtCameraModule;
import club.aetherium.client.util.culling.access.EntityRendererInter;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin<T extends Entity> implements EntityRendererInter<T> {
    @Shadow
    private float thirdPersonDistance;
    @Shadow
    private float thirdPersonDistanceTemp;
    @Shadow
    private Minecraft mc;
    @Shadow
    private ShaderGroup theShaderGroup;
    @Shadow
    private boolean useShader;

    @Inject(method = "hurtCameraEffect", at = @At("HEAD"), cancellable = true)
    private void hurtCameraEffect$HEAD(CallbackInfo ci) {
        if(AetheriumClient.getInstance().getModuleManager().getModule(NoHurtCameraModule.class).isEnabled()) {
            ci.cancel();
        }
    }

    /**
     * @author refactoring
     * @reason Freelook Mod
     */
    @Overwrite
    private void orientCamera (float partialTicks) {
        Entity entity = mc.getRenderViewEntity();
        FreelookModule freelookModule = AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class);

        float f = entity.getEyeHeight();
        double d0 = entity.prevPosX + (entity.posX - entity.prevPosX) * partialTicks;
        double d2 = entity.prevPosY + (entity.posY - entity.prevPosY) * partialTicks + f;

        double d3 = entity.prevPosZ + (entity.posZ - entity.prevPosZ) * partialTicks;

        if (entity instanceof EntityLivingBase && ((EntityLivingBase) entity).isPlayerSleeping()) {
            ++f;
            GlStateManager.translate(0.0f, 0.3f, 0.0f);
            if (!mc.gameSettings.debugCamEnable) {
                final BlockPos blockpos = new BlockPos(entity);
                final IBlockState iblockstate = mc.theWorld.getBlockState(blockpos);
                Block block = iblockstate.getBlock();

                if (block == Blocks.bed) {
                    int j = iblockstate.getValue(BlockBed.FACING).getHorizontalIndex();
                    GlStateManager.rotate((float) (j * 90), 0.0F, 1.0F, 0.0F);
                }
                GlStateManager.rotate(entity.prevRotationYaw + (entity.rotationYaw - entity.prevRotationYaw) * partialTicks + 180.0f, 0.0f, -1.0f, 0.0f);
                GlStateManager.rotate(entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * partialTicks, -1.0f, 0.0f, 0.0f);
            }
        } else if (mc.gameSettings.thirdPersonView > 0) {
            double d4 = thirdPersonDistanceTemp + (thirdPersonDistance - thirdPersonDistanceTemp) * partialTicks;
            if (mc.gameSettings.debugCamEnable) {
                GlStateManager.translate(0.0f, 0.0f, (float) (-d4));
            } else {

                float f2 = freelookModule.getCameraYaw();
                float f3 = freelookModule.getCameraPitch();

                if (mc.gameSettings.thirdPersonView == 2) {
                    f3 += 180.0f;
                }
                final double d5 = -MathHelper.sin(f2 / 180.0f * 3.1415927f) * MathHelper.cos(f3 / 180.0f * 3.1415927f) * d4;
                final double d6 = MathHelper.cos(f2 / 180.0f * 3.1415927f) * MathHelper.cos(f3 / 180.0f * 3.1415927f) * d4;
                final double d7 = -MathHelper.sin(f3 / 180.0f * 3.1415927f) * d4;
                for (int i = 0; i < 8; ++i) {
                    float f4 = (i & 0x1) * 2 - 1;
                    float f5 = (i >> 1 & 0x1) * 2 - 1;
                    float f6 = (i >> 2 & 0x1) * 2 - 1;
                    f4 *= 0.1f;
                    f5 *= 0.1f;
                    f6 *= 0.1f;
                    final MovingObjectPosition movingobjectposition = mc.theWorld.rayTraceBlocks(new Vec3(d0 + f4, d2 + f5, d3 + f6), new Vec3(d0 - d5 + f4 + f6, d2 - d7 + f5, d3 - d6 + f6));
                    if (movingobjectposition != null) {
                        final double d8 = movingobjectposition.hitVec.distanceTo(new Vec3(d0, d2, d3));
                        if (d8 < d4) {
                            d4 = d8;
                        }
                    }
                }
                if (mc.gameSettings.thirdPersonView == 2) {
                    GlStateManager.rotate(180.0f, 0.0f, 1.0f, 0.0f);
                }

                GlStateManager.rotate(freelookModule.getCameraPitch() - f3, 1.0f, 0.0f, 0.0f);
                GlStateManager.rotate(freelookModule.getCameraYaw() - f2, 0.0f, 1.0f, 0.0f);
                GlStateManager.translate(0.0f, 0.0f, (float) (-d4));
                GlStateManager.rotate(f2 - freelookModule.getCameraYaw(), 0.0f, 1.0f, 0.0f);
                GlStateManager.rotate(f3 - freelookModule.getCameraPitch(), 1.0f, 0.0f, 0.0f);
            }
        } else {
            GlStateManager.translate(0.0f, 0.0f, -0.1f);
        }

        if (!mc.gameSettings.debugCamEnable) {
            float yaw = entity.prevRotationYaw + (entity.rotationYaw - entity.prevRotationYaw) * partialTicks + 180.0f;
            final float pitch = entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * partialTicks;
            final float roll = 0.0f;
            if (entity instanceof EntityAnimal) {
                final EntityAnimal entityanimal = (EntityAnimal) entity;
                yaw = entityanimal.prevRotationYawHead + (entityanimal.rotationYawHead - entityanimal.prevRotationYawHead) * partialTicks + 180.0f;
            }

            GlStateManager.rotate(roll, 0.0f, 0.0f, 1.0f);
            GlStateManager.rotate(freelookModule.getCameraPitch(), 1.0f, 0.0f, 0.0f);
            GlStateManager.rotate(freelookModule.getCameraYaw() + 180.0f, 0.0f, 1.0f, 0.0f);
        }

        GlStateManager.translate(0.0f, -f, 0.0f);
        d0 = entity.prevPosX + (entity.posX - entity.prevPosX) * partialTicks;
        d2 = entity.prevPosY + (entity.posY - entity.prevPosY) * partialTicks + f;
        d3 = entity.prevPosZ + (entity.posZ - entity.prevPosZ) * partialTicks;

        ((IEntityRendererMixin) (EntityRenderer) (Object) this).setCloudFog(mc.renderGlobal.hasCloudFog(d0, d2, d3, partialTicks));
    }

    @Inject(method = "getFOVModifier", at = @At("RETURN"), cancellable = true)
    public void getFOVModifier(float partialTicks, boolean useFOVSetting, CallbackInfoReturnable<Float> cir) {
        PlayerEvent.FOVChange event = new PlayerEvent.FOVChange(cir.getReturnValue());
        AetheriumClient.getInstance().getEventManager().post(event);
        cir.setReturnValue(event.getFov());
    }

    @Inject(method = "renderWorldPass", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/EntityRenderer;renderHand:Z", shift = At.Shift.BEFORE))
    private void renderWorldPass(int pass, float partialTicks, long finishTimeNano, CallbackInfo ci) {
        AetheriumClient.getInstance().getEventManager().post(new Render2D.Render3D(partialTicks));
    }

    @Inject(method = "renderWorldPass", slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/util/EnumWorldBlockLayer;TRANSLUCENT:Lnet/minecraft/util/EnumWorldBlockLayer;")), at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderGlobal;renderBlockLayer(Lnet/minecraft/util/EnumWorldBlockLayer;DILnet/minecraft/entity/Entity;)I", ordinal = 0))
    private void renderWorldPassPre(CallbackInfo ci) {
        GlStateManager.enablePolygonOffset();
        GlStateManager.doPolygonOffset(-0.325F, -0.325F);
    }

    @Inject(method = "renderStreamIndicator", at = @At("HEAD"), cancellable = true)
    private void cancelStreamIndicator(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "renderWorldPass", slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/util/EnumWorldBlockLayer;TRANSLUCENT:Lnet/minecraft/util/EnumWorldBlockLayer;")), at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderGlobal;renderBlockLayer(Lnet/minecraft/util/EnumWorldBlockLayer;DILnet/minecraft/entity/Entity;)I", ordinal = 0, shift = At.Shift.AFTER))
    private void renderWorldPassPost(CallbackInfo ci) {
        GlStateManager.disablePolygonOffset();
    }


    @Inject(method = "updateCameraAndRender", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/shader" + "/Framebuffer;bindFramebuffer(Z)V", shift = At.Shift.BEFORE))
    public void updateCameraAndRender$INVOKE$SHADER(float partialTicks, long nanoTime, CallbackInfo ci) {

        List<ShaderGroup> shaders = new ArrayList<>();

        if (this.theShaderGroup != null && this.useShader) {
            shaders.add(this.theShaderGroup);
        }

        ShaderGroup motionBlur = MotionBlurShader.getInstance().getShader();

        if(AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class).isEnabled() && AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class).getModeSetting("Blur Mode").getValue().equalsIgnoreCase("Shader")) {
            if (motionBlur != null){
                shaders.add(motionBlur);
            }

            for (ShaderGroup shader : shaders){
                GlStateManager.pushMatrix();
                GlStateManager.loadIdentity();
                shader.loadShaderGroup(partialTicks);
                GlStateManager.popMatrix();
            }
        }
    }

    @Inject(method = "updateCameraAndRender", at = @At(value = "INVOKE_STRING", target = "Lnet/minecraft/profiler/Profiler;startSection(Ljava/lang/String;)V", args = "ldc=mouse"))
    private void updateCameraAndRender(float partialTicks, long nanoTime, CallbackInfo ci) {
        AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).overrideMouse();
    }

    @Inject(method = "setupCameraTransform", at = @At("HEAD"), cancellable = true)
    private void setupCameraTransform(CallbackInfo ci) {
        AetheriumClient.getInstance().getModuleManager().getModule(FreelookModule.class).overrideMouse();
    }

    @Redirect(method = "setupCameraTransform", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/EntityRenderer;setupViewBobbing(F)V"))
    public void setupCameraTransform(EntityRenderer entityRenderer, float f) {
        if(!AetheriumClient.getInstance().getModuleManager().getModule(MinimalBobbingModule.class).isEnabled()) {
            this.setupViewBobbing(f);
        }
    }

    @Shadow private void setupViewBobbing(float partialTicks) { throw new AssertionError(); }
}