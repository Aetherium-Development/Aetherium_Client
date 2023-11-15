package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import net.minecraft.client.multiplayer.ServerData;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "serverip", category = IMetadata.Category.HUD)
public class ModuleServerIP extends AbstractModule {

    public ModuleServerIP() {
        super();
    }

    @Override
    public String getText() {
        return getServerIP();
    }

    private String getServerIP() {
        ServerData serverData = mc.getCurrentServerData();

        if (serverData != null) {
            return serverData.serverIP;
        } else {
            return "Singleplayer";
        }
    }
}