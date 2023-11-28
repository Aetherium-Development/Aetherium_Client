package club.aetherium.client.mixin;

import club.aetherium.client.util.funcprov.Lwjgl2FunctionProvider;
import org.lwjgl.system.FunctionProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
@Mixin(targets = "org.lwjgl.nanovg.NanoVGGLConfig")
public class NanoVGGLConfigMixin {
    @Inject(method = "getFunctionProvider", at = @At("HEAD"),
            cancellable = true, remap = false)
    private static void getFunctionProvider(String className, CallbackInfoReturnable<FunctionProvider> cir) {
        cir.setReturnValue(new Lwjgl2FunctionProvider());
    }
}