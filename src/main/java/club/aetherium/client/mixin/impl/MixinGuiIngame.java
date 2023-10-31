package club.aetherium.client.mixin.impl;

import club.aetherium.api.event.EventManager;
import club.aetherium.api.manager.ModuleManager;
import club.aetherium.api.module.Module;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Render2D;
import net.minecraft.client.gui.GuiIngame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.InvocationTargetException;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Mixin(GuiIngame.class)
public class MixinGuiIngame {

    @Inject(method = "renderGameOverlay", at = @At("RETURN"))
    public void injectRenderGameOverlay(float partialTicks, CallbackInfo ci) {
        AetheriumClient.getInstance().getModuleManager().getModules().forEach(Module::onModuleRender);
    }
}
