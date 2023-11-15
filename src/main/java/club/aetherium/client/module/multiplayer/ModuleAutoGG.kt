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

@IMetadata(key = "autogg", category = IMetadata.Category.MULTIPLAYER)
public class ModuleAutoGG extends AbstractModule {
    private long lastTrigger;

    public ModuleAutoGG() {
        super();
    }


    @Listen
    public void onChat(EventChat ev) {
        Pattern pattern = Pattern.compile("((((1st(( killer)|( place))?)|((the )?winn((ers?)|(ing team)))|((the )?last ((person)|(team)) standing))( #1)?(( is)|( are)|(:)|( -)) .+)|(.+ ((((is)|(are)) (((the)? winners?)))|(((have )|(has ))?won( the ((game)|(duel)))?))))\\.?!?", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(ev.getMessage().getUnformattedText());

        if (this.state()) {
            if (System.currentTimeMillis() > lastTrigger + 1000L && matcher.find()) {
                mc.thePlayer.sendChatMessage("gg");
                mc.ingameGUI.getChatGUI().addToSentMessages("gg");
                lastTrigger = System.currentTimeMillis();
            }
        }
    }
}