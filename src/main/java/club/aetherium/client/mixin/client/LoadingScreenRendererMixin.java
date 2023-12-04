package club.aetherium.client.mixin.client;

import net.minecraft.client.LoadingScreenRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 */
@Mixin(LoadingScreenRenderer.class)
public class LoadingScreenRendererMixin {
    @Inject(method = "setLoadingProgress", at = @At("HEAD"), cancellable = true)
    private void legacy$skipProgress(int progress, CallbackInfo ci) {
        ci.cancel();
    }
}
