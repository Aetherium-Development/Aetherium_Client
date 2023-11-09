package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.util.impl.math.TimerUtil;
import club.aetherium.client.events.Tick;
import com.google.common.eventbus.Subscribe;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project aetherium.client
 */
@ModuleMetadata(name = "Auto Tip", description = "Automatically tips all the boosters on Hypixel.", category = MetaCategory.MULTIPLAYER)
public class AutoTipModule extends Module {
    private final TimerUtil timer = new TimerUtil();

    @Subscribe
    public void onTick(Tick e) {
        boolean flag;

        if (mc.getCurrentServerData() == null) {
            flag = false;
        } else {
            String serverIp = mc.getCurrentServerData().serverIP;
            flag = serverIp.toLowerCase().endsWith("hypixel.net") || serverIp.toLowerCase().endsWith("hypixel.io");
        }

        if (this.timer.delay(600000) && flag) {
            this.mc.thePlayer.sendChatMessage("/tip all");
            this.timer.reset();
        }
    }
}