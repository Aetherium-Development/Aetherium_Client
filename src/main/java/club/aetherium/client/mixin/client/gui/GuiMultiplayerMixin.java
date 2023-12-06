package club.aetherium.client.mixin.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 */
@Mixin(GuiMultiplayer.class)
public abstract class GuiMultiplayerMixin {
    @Shadow
    public abstract void connectToServer(ServerData entry);

    @Inject(method = {"connectToServer"}, at = {@At("HEAD")}, cancellable = true)
    private void onConnect(ServerData entry, CallbackInfo callbackInfo) {
        Minecraft client = Minecraft.getMinecraft();
        if (client.getCurrentServerData() != null && client.theWorld == null && client.currentScreen instanceof GuiConnecting) {
            callbackInfo.cancel();
        }

        if (client.getCurrentServerData() != null && client.theWorld != null) {
            client.theWorld.sendQuittingDisconnectingPacket();
            client.loadWorld(null);
        }
    }
}
