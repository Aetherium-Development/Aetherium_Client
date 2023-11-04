package club.aetherium.client.modules.multiplayer;

import club.aetherium.api.event.PlayerEvent;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;

import java.util.Arrays;

/**
 * AutoGG Module
 *
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 *
 */

// Forked from old Aetherium Code - zslddd
@ModuleMetadata(name = "Auto GG", description = "Automatically sends GG when you finish a game", hud = false)
public class AutoGGModule extends Module {
    private long lastTrigger;

    @Subscribe
    public void onChat(PlayerEvent.Chat ev) {
        if (this.isEnabled()) {
            if (System.currentTimeMillis() > lastTrigger + 1000L && Arrays.asList(getHypixelTrigger().split("\n")).stream().anyMatch(trigger -> ev.getMessage().getUnformattedText().contains(trigger))) {
                Minecraft.getMinecraft().thePlayer.sendChatMessage("gg");
                Minecraft.getMinecraft().ingameGUI.getChatGUI().addToSentMessages("gg");
                lastTrigger = System.currentTimeMillis();
            }
        }
    }

    public static String getHypixelTrigger()
    {
        return "1st Killer - \n" +
                "1st Place - \n" +
                "Winner: \n" +
                "WINNER!\n" +
                " - Damage Dealt - \n" +
                "Winning Team -\n" +
                "1st - \n" +
                "Winners: \n" +
                "Winner: \n" +
                "Winning Team: \n" +
                " won the game!\n" +
                "Top Seeker: \n" +
                "1st Place: \n" +
                "Last team standing!\n" +
                "Winner #1 (\n" +
                "Top Survivors\n" +
                "Winners - \n" +
                "Sumo Duel - \n";
    }

}
