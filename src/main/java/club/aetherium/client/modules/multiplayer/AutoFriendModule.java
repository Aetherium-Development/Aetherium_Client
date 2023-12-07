package club.aetherium.client.modules.multiplayer;

import club.aetherium.client.events.EventPlayer;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Auto Friend", description = "Automatically accepts friend requests on Hypixel.", hud = false, category = ModuleCategory.MULTIPLAYER)
public class AutoFriendModule extends Module {
    private Pattern pattern;

    @Override
    public void init() {
        this.pattern = Pattern.compile("§m----------------------------------------------------Friend request from (?<name>.+)\\[ACCEPT\\] - \\[DENY\\] - \\[IGNORE\\].*");
    }

    @Subscribe
    public void onChat(EventPlayer.Chat evt) {
        if (this.isEnabled() && Minecraft.getMinecraft().getCurrentServerData() != null && Minecraft.getMinecraft().getCurrentServerData().serverIP != null) {
            final Matcher matcher = this.pattern.matcher(evt.getMessage().getUnformattedText().replace("\n", ""));
            if (matcher.matches()) {
                String name = matcher.group("name");
                if (name.startsWith("[")) {
                    name = name.substring(name.indexOf("] ") + 2);
                }
                Minecraft.getMinecraft().thePlayer.sendChatMessage("/friend accept " + name);
            }
        }
    }
}