package club.aetherium.client.module.multiplayer;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.client.event.EventChat;
import club.aetherium.utils.SoundUtil;
import io.github.nevalackin.radbus.Listen;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "mention", category = IMetadata.Category.MULTIPLAYER)
public class ModuleMention extends AbstractModule {
    private long lastTrigger;

    public ModuleMention() {
        super();
    }

    @Listen
    public void onChat(EventChat ev) {
        if (this.state()) {
            String[] messageParts = ev.getMessage().getUnformattedText().split(" ", 2);

            if (messageParts.length > 1 && messageParts[1].contains(mc.getSession().getUsername())) {
                SoundUtil.ring();
            }
        }
    }
}