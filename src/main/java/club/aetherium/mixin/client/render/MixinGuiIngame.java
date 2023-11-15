package club.aetherium.mixin.client.render;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.EventRender2D;
import club.aetherium.client.render.UI;
import kotlin.Unit;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiIngame.class)
public class MixinGuiIngame {
    @Inject(method = "renderGameOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GlStateManager;color(FFFF)V", ordinal = 2, shift = At.Shift.BEFORE), cancellable = true)
    public void aetherium$renderGameOverlay(CallbackInfo ci) {
        UI.INSTANCE.render(() -> {
            Aetherium.INSTANCE.getBus().publish(new EventRender2D(true));
            return Unit.INSTANCE;
        });
        Aetherium.INSTANCE.getBus().publish(new EventRender2D(false));
    }
}
