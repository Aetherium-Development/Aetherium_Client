package club.aetherium.client.mixin.impl;

import club.aetherium.api.event.PlayerEvent;
import club.aetherium.client.AetheriumClient;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.IChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 05-11-2023
 * @project Aetherium_Client
 */
@Mixin(GuiNewChat.class)
public class GuiNewChatMixin {
    @Inject(method = "printChatMessage", at = @At("HEAD"))
    public void printChatMessage(IChatComponent message, CallbackInfo ci) {
        AetheriumClient.getInstance().getEventManager().post(new PlayerEvent.Chat(message));
    }
}