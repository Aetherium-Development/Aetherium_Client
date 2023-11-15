package club.aetherium.client.module.multiplayer;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.client.event.EventTick;
import io.github.nevalackin.radbus.Listen;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "autotip", category = IMetadata.Category.MULTIPLAYER)
public class ModuleAutoTip extends AbstractModule {
    private long lastTime;

    public ModuleAutoTip() {
        super();
    }

    @Listen
    public void onTick(EventTick e) {
        try {
            boolean flag;

            if (mc.getCurrentServerData() == null) {
                flag = false;
            } else {
                String serverIp = mc.getCurrentServerData().serverIP;
                flag = serverIp.toLowerCase().endsWith("hypixel.net") || serverIp.toLowerCase().endsWith("hypixel.io");
            }

            if (System.currentTimeMillis() - lastTime > 200000 && flag) { // every 20 minutes
                if(mc.thePlayer != null) {
                    this.mc.thePlayer.sendChatMessage("/tip all");
                    lastTime = System.currentTimeMillis();
                }
            }
        } catch (Exception ignored) {
        }
    }
}