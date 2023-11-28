package club.aetherium.client.modules.multiplayer;

import club.aetherium.api.event.PlayerEvent;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * AutoGG Module
 *
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 *
 */

// Forked from old Aetherium Code - zslddd
@ModuleMetadata(name = "Auto GG", description = "Automatically sends GG when you finish a game", category = MetaCategory.MULTIPLAYER, hud = false)
public class AutoGGModule extends Module {
    private long lastTrigger;

    @Subscribe
    public void onChat(PlayerEvent.Chat ev) {
        Pattern pattern = Pattern.compile("((((1st(( killer)|( place))?)|((the )?winn((ers?)|(ing team)))|((the )?last ((person)|(team)) standing))( #1)?(( is)|( are)|(:)|( -)) .+)|(.+ ((((is)|(are)) (((the)? winners?)))|(((have )|(has ))?won( the ((game)|(duel)))?))))\\.?!?", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(ev.getMessage().getUnformattedText());

        if (this.isEnabled()) {
            if (System.currentTimeMillis() > lastTrigger + 1000L && matcher.find()) {
                Minecraft.getMinecraft().thePlayer.sendChatMessage("gg");
                Minecraft.getMinecraft().ingameGUI.getChatGUI().addToSentMessages("gg");
                lastTrigger = System.currentTimeMillis();
            }
        }
    }
}
