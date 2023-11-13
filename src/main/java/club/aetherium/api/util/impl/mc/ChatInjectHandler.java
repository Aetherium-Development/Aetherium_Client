package club.aetherium.api.util.impl.mc;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Tick;
import club.aetherium.client.mixin.IGuiIngameMixin;
import club.aetherium.client.ui.screen.BetterChatScreen;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
public class ChatInjectHandler {
    public static BetterChatScreen chatGUI;
    @Subscribe
    public void onClientTick(Tick event) {
        AetheriumClient.getInstance().getEventManager().unregister(this);
        chatGUI = new BetterChatScreen(Minecraft.getMinecraft());
        ((IGuiIngameMixin)Minecraft.getMinecraft().ingameGUI).setPersistantChatGUI(chatGUI);
    }
}