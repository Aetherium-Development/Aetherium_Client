package club.aetherium.client.modules.multiplayer;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.api.util.impl.math.TimerUtil;
import club.aetherium.client.events.EventTick;
import com.google.common.eventbus.Subscribe;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project aetherium.client
 */
@ModuleMetadata(name = "Auto Tip", description = "Automatically tips all the boosters on Hypixel.", category = ModuleCategory.MULTIPLAYER, hud = false)
public class AutoTipModule extends Module {
    private final TimerUtil timer = new TimerUtil();

    @Subscribe
    public void onTick(EventTick e) {
        try {
            boolean flag;

            if (mc.getCurrentServerData() == null) {
                flag = false;
            } else {
                String serverIp = mc.getCurrentServerData().serverIP;
                flag = serverIp.toLowerCase().endsWith("hypixel.net") || serverIp.toLowerCase().endsWith("hypixel.io");
            }

            if (this.timer.delay(200000) && flag) { // every 20 minutes
                if(mc.thePlayer != null) {
                    this.mc.thePlayer.sendChatMessage("/tip all");
                    this.timer.reset();
                    Logger.info("[Auto Tip] Tipped all boosters!");
                }
            }
        } catch (Exception ignored) {
        }
    }
}