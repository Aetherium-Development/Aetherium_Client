package club.aetherium.client.mixin.impl;

import club.aetherium.api.module.Module;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Render2D;
import club.aetherium.client.modules.player.NoPumpkinModule;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Mixin(GuiIngame.class)
public class GuiIngameMixin {

    @Inject(method = "renderGameOverlay", at = @At("RETURN"))
    public void injectRenderGameOverlay(float partialTicks, CallbackInfo ci) {
        Render2D render2D = new Render2D();
        AetheriumClient.getInstance().getEventManager().post(render2D);
    }

    @Inject(method = "renderPumpkinOverlay", at = @At("RETURN"), cancellable = true)
    public void injectRenderPumpkinOverlay(CallbackInfo ci) {
        if(AetheriumClient.getInstance().getModuleManager().getModule(NoPumpkinModule.class).isEnabled()) {
            ci.cancel();
        }
    }
}
