package club.aetherium.client.module.multiplayer;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.client.event.EventChat;
import io.github.nevalackin.radbus.Listen;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "autofriend", category = IMetadata.Category.MULTIPLAYER)
public class ModuleAutoFriend extends AbstractModule {
    private final Pattern pattern;

    public ModuleAutoFriend() {
        super();
        this.pattern = Pattern.compile("§m----------------------------------------------------Friend request from (?<name>.+)\\[ACCEPT\\] - \\[DENY\\] - \\[IGNORE\\].*");
    }

    @Listen
    public void onChat(EventChat evt) {
        if (this.state() && mc.getCurrentServerData() != null && mc.getCurrentServerData().serverIP != null) {
            final Matcher matcher = this.pattern.matcher(evt.getMessage().getUnformattedText().replace("\n", ""));
            if (matcher.matches()) {
                String name = matcher.group("name");
                if (name.startsWith("[")) {
                    name = name.substring(name.indexOf("] ") + 2);
                }
                mc.thePlayer.sendChatMessage("/friend accept " + name);
            }
        }
    }
}