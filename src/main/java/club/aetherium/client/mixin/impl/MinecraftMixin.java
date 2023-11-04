package club.aetherium.client.mixin.impl;

import club.aetherium.bridge189.Ref;
import club.aetherium.bridge189.bridge.MinecraftBridge;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Tick;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.Display;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;



/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Mixin(Minecraft.class)
public class MinecraftMixin implements MinecraftBridge {
    @Inject(method = "startGame", at = @At("RETURN"))
    public void startGame$HEAD(CallbackInfo ci) {
        Ref.getInstance().setMinecraft(this);
        new AetheriumClient().start();
    }

    @Inject(method = "shutdownMinecraftApplet", at = @At("HEAD"))
    public void shutdown$HEAD(CallbackInfo ci) {
        AetheriumClient.getInstance().stop();
    }

    @Override
    public void aetherium_Client$setTitle(String title) {
        Display.setTitle(title); }

    @Inject(method = "runTick", at = @At("RETURN"))
    public void runTick$RETURN(CallbackInfo ci) {
        AetheriumClient.getInstance().getEventManager().post(new Tick());
    }
}

