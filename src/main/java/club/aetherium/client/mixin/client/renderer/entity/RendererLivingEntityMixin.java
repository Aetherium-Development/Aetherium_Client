package club.aetherium.client.mixin.client.renderer.entity;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.HitColorModule;
import club.aetherium.client.modules.player.OldAnimationsModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author thepython
 * @date 05-11-2023
 * @project Aetherium_Client
 */
@Mixin(RendererLivingEntity.class)
public class RendererLivingEntityMixin<T extends EntityLivingBase> extends Render<T> {
    protected RendererLivingEntityMixin(RenderManager renderManager) {
        super(renderManager);
    }

    @Override
    protected ResourceLocation getEntityTexture(T entity) {
        return null;
    }

    @Inject(method = "doRender", at = @At("HEAD"), cancellable = true)
    public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks, CallbackInfo ci) {
        if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Don't render armor stands").getValue() & entity instanceof EntityArmorStand) {
            ci.cancel();
        }

        if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Don't render invisible players").getValue() & entity.isInvisible() && entity instanceof EntityPlayer) {
            ci.cancel();
        }
    }

    @ModifyArg(method = { "renderLayers" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/RendererLivingEntity;setBrightness(Lnet/minecraft/entity/EntityLivingBase;FZ)Z"))
    private boolean combineTextures(final boolean shouldCombine) {
        return (OldAnimationsModule.instance.isEnabled() && OldAnimationsModule.instance.damage.getValue()) || shouldCombine;
    }

    @Inject(method = "canRenderName(Lnet/minecraft/entity/EntityLivingBase;)Z", at = @At("HEAD"), cancellable = true)
    private void handleBetterF1AndShowOwnNametag(T entity, CallbackInfoReturnable<Boolean> cir) {
        if (AetheriumClient.getInstance().getSettings().getBooleanSetting("Better GUI").getValue() && !Minecraft.isGuiEnabled()) cir.setReturnValue(false);
        else if (entity == renderManager.livingPlayer && !entity.isInvisible() && AetheriumClient.getInstance().getSettings().getBooleanSetting("Show own nametag").getValue()) cir.setReturnValue(true);
    }

    private boolean isHitColorEnabled() {
        return AetheriumClient.getInstance().getModuleManager().getModule("Hit Color").isEnabled();
    }

    @ModifyArg(
            method="setBrightness",
            at = @At(value = "INVOKE", target = "Ljava/nio/FloatBuffer;put(F)Ljava/nio/FloatBuffer;", ordinal = 0),
            index = 0
    )
    private float mixinRed(float f) {
        return isHitColorEnabled() ? (float) AetheriumClient.getInstance().getModuleManager().getModule("Hit Color").getColorSetting("Color").getValue().getRed() / 255 : 1.0F;
    }

    @ModifyArg(
            method="setBrightness",
            at = @At(value = "INVOKE", target = "Ljava/nio/FloatBuffer;put(F)Ljava/nio/FloatBuffer;", ordinal = 1),
            index = 0
    )
    private float mixinGreen(float f) {
        return isHitColorEnabled() ? (float) AetheriumClient.getInstance().getModuleManager().getModule("Hit Color").getColorSetting("Color").getValue().getGreen() / 255 : 0.0F;
    }

    @ModifyArg(
            method="setBrightness",
            at = @At(value = "INVOKE", target = "Ljava/nio/FloatBuffer;put(F)Ljava/nio/FloatBuffer;", ordinal = 2),
            index = 0
    )
    private float mixinBlue(float f) {
        return isHitColorEnabled() ? (float) AetheriumClient.getInstance().getModuleManager().getModule("Hit Color").getColorSetting("Color").getValue().getBlue() / 255 : 0.0F;
    }

}
