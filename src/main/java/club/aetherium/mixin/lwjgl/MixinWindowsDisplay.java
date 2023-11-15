package club.aetherium.mixin.lwjgl;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Mixin(targets = "org.lwjgl.opengl.WindowsDisplay")
public abstract class MixinWindowsDisplay {
    @Inject(method = "doHandleMessage", at = @At("HEAD"), cancellable = true, remap = false)
    private void doHandleMessage(long hwnd, int msg, long wParam, long lParam, long millis,
                                 CallbackInfoReturnable<Long> callback) {
        if (msg == 0x020B) {
            if ((wParam >> 16) == 1L) {
                handleMouseButton(3, 1, millis);
            } else {
                handleMouseButton(4, 1, millis);
            }
            callback.setReturnValue(1L);
        }
    }

    @Shadow
    protected abstract void handleMouseButton(int button, int state, long millis);
}