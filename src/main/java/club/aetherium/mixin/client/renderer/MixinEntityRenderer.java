package club.aetherium.mixin.client.renderer;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.module.general.ModuleMinimalBobbing;
import club.aetherium.client.module.misc.ModuleNoHurtCamera;
import net.minecraft.client.renderer.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@Mixin(EntityRenderer.class)
public abstract class MixinEntityRenderer {
    @Shadow protected abstract void setupViewBobbing(float p_78475_0_);

    @Redirect(method = "setupCameraTransform", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/EntityRenderer;setupViewBobbing(F)V"))
    public void aetherium$setupCameraTransform(EntityRenderer entityRenderer, float f) {
        if(!Aetherium.moduleManager.getModule(ModuleMinimalBobbing.class).state()) {
            this.setupViewBobbing(f);
        }
    }

    @Inject(method = "hurtCameraEffect", at = @At("HEAD"), cancellable = true)
    private void aetherium$hurtCameraEffect$HEAD(CallbackInfo ci) {
        if(Aetherium.moduleManager.getModule(ModuleNoHurtCamera.class).state()) {
            ci.cancel();
        }
    }

}