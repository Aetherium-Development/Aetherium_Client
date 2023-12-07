package club.aetherium.client.modules.multiplayer;

import club.aetherium.client.events.EventPlayer;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.util.impl.general.SoundUtil;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;

/**
 * AutoGG Module
 *
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 *
 */

@ModuleMetadata(name = "Mention", description = "Plays a sound when you are mentioned in chat", hud = false, category = ModuleCategory.MULTIPLAYER)
public class MentionModule extends Module {
    private long lastTrigger;

    @Subscribe
    public void onChat(EventPlayer.Chat ev) {
        if (this.isEnabled()) {
            String[] messageParts = ev.getMessage().getUnformattedText().split(" ", 2);

            if (messageParts.length > 1 && messageParts[1].contains(Minecraft.getMinecraft().getSession().getUsername())) {
                SoundUtil.ring();
            }
        }
    }
}
