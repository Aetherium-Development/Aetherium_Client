package club.aetherium.client.modules.multiplayer;

import club.aetherium.client.events.EventPlayer;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;

import javax.swing.*;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Auto GLHF", description = "Automatically sends GLHF before a game in Hypixel.", category = ModuleCategory.MULTIPLAYER, hud = false)
public class AutoGLHFModule extends Module {
    private long lastTrigger;
    private boolean shouldSend;


    @Subscribe
    public void onChat(EventPlayer.Chat evt) {
        if (isEnabled() && Minecraft.getMinecraft().getCurrentServerData() != null && Minecraft.getMinecraft().getCurrentServerData().serverIP != null && System.currentTimeMillis() > this.lastTrigger + 1000L && evt.getMessage().getUnformattedText().contains("The game starts in ") && !evt.getMessage().getUnformattedText().contains(":")) {
            final int timeLeft = Integer.parseInt(evt.getMessage().getUnformattedText().replaceAll("\\D+", ""));
            if (timeLeft <= 10) {
                final Timer t = new Timer((timeLeft + 1) * 1000, event -> {
                    Minecraft.getMinecraft().thePlayer.sendChatMessage("/achat GLHF");
                    Minecraft.getMinecraft().ingameGUI.getChatGUI().addToSentMessages("/achat GLHF");
                    this.lastTrigger = System.currentTimeMillis();
                });
                t.setRepeats(false);
                t.start();
            }
        }
    }
}