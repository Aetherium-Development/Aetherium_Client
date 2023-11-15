package club.aetherium.utils;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.EventTick;
import club.aetherium.client.ui.ScreenBetterChat;
import club.aetherium.mixin.client.render.IMixinGuiIngame;
import io.github.nevalackin.radbus.Listen;
import net.minecraft.client.Minecraft;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
public class ChatInjectUtil {
    @Listen
    public void tick(EventTick event) {
        Aetherium.INSTANCE.getBus().unsubscribe(this);
        ((IMixinGuiIngame)Minecraft.getMinecraft().ingameGUI).aetherium$setPersistantChatGUI(new ScreenBetterChat(Minecraft.getMinecraft()));
    }
}