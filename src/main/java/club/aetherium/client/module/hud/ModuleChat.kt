package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.api.setting.type.BooleanSetting;
import club.aetherium.api.setting.type.ColorSetting;
import club.aetherium.client.event.EventChat;
import io.github.nevalackin.radbus.Listen;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.EnumChatFormatting;

import java.awt.*;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "chat", category = IMetadata.Category.HUD)
public class ModuleChat extends AbstractModule {
    public static ModuleChat INSTANCE;

    public ColorSetting color;
    public BooleanSetting shadow;
    public BooleanSetting compactChat;
    public BooleanSetting smoothChat;

    private String lastMessage = "";
    private int line, amount;

    public ModuleChat() {
        super();

        INSTANCE = this;

        color = addSetting(new ColorSetting(new Color(0, 0, 0, 100), "color"));
        shadow = addSetting(new BooleanSetting(true, "shadow"));
        compactChat = addSetting(new BooleanSetting(true, "compactchat"));
        smoothChat = addSetting(new BooleanSetting(true, "smoothchat"));
    }


    @Listen
    public void chat(EventChat event) {
        if(!state()) return;
        if(!compactChat.getValue()) return;

        GuiNewChat guiNewChat = mc.ingameGUI.getChatGUI();
        if (lastMessage.equals(event.getMessage().getUnformattedText())) {
            guiNewChat.deleteChatLine(line);
            amount++;
            lastMessage = event.getMessage().getUnformattedText();
            event.getMessage().appendText(EnumChatFormatting.GRAY + " (x" + amount + ")");
        } else {
            amount = 1;
            lastMessage = event.getMessage().getUnformattedText();
        }

        line++;

        if (!event.getCancelled()) {
            guiNewChat.printChatMessageWithOptionalDeletion(event.getMessage(), line);
        }

        if (line > 256) {
            line = 0;
        }

        event.setCancelled(true);
    }
}