package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

/**
 * Server IP Module
 *
 * @author zslddd
 * @date 02-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Server IP", description = "Shows the Server IP on the screen")
public class ServerIPModule extends Module {
    @Override
    public String getText() {
        return getServerIP();
    }

    private String getServerIP() {
        Minecraft mc = Minecraft.getMinecraft();
        ServerData serverData = mc.getCurrentServerData();

        if (serverData != null) {
            return serverData.serverIP;
        } else {
            return "Not connected to a server";
        }
    }
}
