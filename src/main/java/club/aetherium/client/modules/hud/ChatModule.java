package club.aetherium.client.modules.hud;

import club.aetherium.api.event.PlayerEvent;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ColorSetting;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.EnumChatFormatting;

import java.awt.*;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Chat", description = "Allows you to customize the chatbox.", hud = false    )
public class ChatModule extends Module {
    public ColorSetting color;
    public BooleanSetting shadow;
    public BooleanSetting compactChat;

    public static ChatModule instance;
    private String lastMessage = "";
    private int line, amount;

    @Override
    public void init() {
        color = new ColorSetting("Color", new Color(0, 0, 0, 120));
        this.shadow = new BooleanSetting("Shadow", true);
        this.compactChat = new BooleanSetting("Compact Chat", true);
        addSetting(new BooleanSetting("Smooth Chat", true));
        color.setAlpha(120);
        addSetting(color);
        addSetting(shadow);
        addSetting(compactChat);
        ChatModule.instance = this;
    }


    @Subscribe
    public void chat(PlayerEvent.Chat event) {
        if(!isEnabled()) return;
        if(!compactChat.getValue()) return;

        GuiNewChat guiNewChat = Minecraft.getMinecraft().ingameGUI.getChatGUI();
        if (lastMessage.equals(event.getMessage().getUnformattedText())) {
            guiNewChat.deleteChatLine(line);
            amount++;
            lastMessage = event.getMessage().getUnformattedText();
            event.getMessage().appendText(EnumChatFormatting.GRAY + " (" + amount + "x)");
        } else {
            amount = 1;
            lastMessage = event.getMessage().getUnformattedText();
        }

        line++;

        if (!event.isCanceled()) {
            guiNewChat.printChatMessageWithOptionalDeletion(event.getMessage(), line);
        }

        if (line > 256) {
            line = 0;
        }

        event.setCanceled(true);
    }
}