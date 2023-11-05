package club.aetherium.client.mixin.impl;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.HitColorModule;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * @author thepython
 * @date 05-11-2023
 * @project Aetherium_Client
 */
@Mixin(RendererLivingEntity.class)
public class RendererLivingEntityMixin {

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
