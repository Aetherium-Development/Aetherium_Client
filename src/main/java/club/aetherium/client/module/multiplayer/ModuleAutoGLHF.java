package club.aetherium.client.module.multiplayer;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.client.event.EventChat;
import io.github.nevalackin.radbus.Listen;

import javax.swing.*;


/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "autoglhf", category = IMetadata.Category.MULTIPLAYER)
public class ModuleAutoGLHF extends AbstractModule {
    private long lastTrigger;
    private boolean shouldSend;

    public ModuleAutoGLHF() {
        super();
        this.shouldSend = true;
    }

    @Listen
    public void onChat(EventChat evt) {
        if (this.state() && mc.getCurrentServerData() != null && mc.getCurrentServerData().serverIP != null && System.currentTimeMillis() > this.lastTrigger + 1000L && evt.getMessage().getUnformattedText().contains("The game starts in ") && !evt.getMessage().getUnformattedText().contains(":") && this.shouldSend) {
            final int timeLeft = Integer.parseInt(evt.getMessage().getUnformattedText().replaceAll("\\D+", ""));
            if (timeLeft <= 10) {
                this.shouldSend = false;
                final Timer t = new Timer((timeLeft + 1) * 1000, event -> {
                    mc.thePlayer.sendChatMessage("/achat GL HF!");
                    mc.ingameGUI.getChatGUI().addToSentMessages("/achat GL HF!");
                    this.lastTrigger = System.currentTimeMillis();
                    this.shouldSend = true;
                });
                t.setRepeats(false);
                t.start();
            }
        }
    }
}