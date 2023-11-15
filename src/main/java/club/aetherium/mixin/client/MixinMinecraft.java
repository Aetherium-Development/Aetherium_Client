package club.aetherium.mixin.client;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.EventTick;
import club.aetherium.client.module.misc.ModuleMotionBlur;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MixinMinecraft {
    @Shadow public GuiScreen currentScreen;

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiIngame;<init>(Lnet/minecraft/client/Minecraft;)V"))
    public void aetherium$startGame(CallbackInfo ci) {
        Aetherium.INSTANCE.postInit();
    }

    @Inject(method = "runTick", at = @At("HEAD"))
    public void aetherium$runTick(CallbackInfo ci) {
        Aetherium.INSTANCE.getBus().publish(new EventTick());
    }

    @Inject(method = "runGameLoop", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;updateDisplay()V"))
    public void aetherium$runGameLoop(CallbackInfo ci) {
        if (Aetherium.moduleManager.getModule(ModuleMotionBlur.class).state() && this.currentScreen == null) {
            ModuleMotionBlur.createAccumulation();
        }
    }
}
