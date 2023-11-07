package club.aetherium.client.modules.multiplayer;

import club.aetherium.api.event.PlayerEvent;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;

/**
 * AutoGG Module
 *
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 *
 */

@ModuleMetadata(name = "Mention", description = "Plays a sound when you are mentioned in chat", hud = false)
public class MentionModule extends Module {
    private long lastTrigger;

    @Subscribe
    public void onChat(PlayerEvent.Chat ev) {
        if (this.isEnabled()) {

        }
    }
}
