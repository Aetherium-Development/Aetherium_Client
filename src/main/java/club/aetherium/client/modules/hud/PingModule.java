package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "Ping", description = "Display your ping to the server")
public class PingModule extends Module {
    private Minecraft mc = Minecraft.getMinecraft();

    public String getText() {
        Minecraft mc = Minecraft.getMinecraft();
        ServerData serverData = mc.getCurrentServerData();

        if (serverData != null) {
            return ((this.mc.getNetHandler() != null && this.mc.getNetHandler().getPlayerInfo(this.mc.thePlayer.getUniqueID()) != null) ? String.valueOf(this.mc.getNetHandler().getPlayerInfo(this.mc.thePlayer.getUniqueID()).getResponseTime()) : -1) + " ms";
        } else {
            return "Singleplayer";
        }
    }
}