package club.aetherium.client.mixin.client.gui;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventPlayer;
import club.aetherium.client.modules.hud.ChatModule;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.IChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 05-11-2023
 * @project Aetherium_Client
 */
@Mixin(GuiNewChat.class)
public class GuiNewChatMixin {
    @Inject(method = "printChatMessage", at = @At("HEAD"), cancellable = true)
    public void printChatMessage(IChatComponent message, CallbackInfo ci) {
        EventPlayer.Chat event = new EventPlayer.Chat(message);
        AetheriumClient.getInstance().getEventManager().post(event);
        if(event.isCanceled()) {
            ci.cancel();
        }
    }

    @Redirect(method = "drawChat", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiNewChat;drawRect(IIIII)V", ordinal = 0))
    private void drawRect(final int left, final int top, final int right, final int bottom, final int color) {
        Gui.drawRect(left, top, right, bottom, ChatModule.instance.isEnabled() ? ChatModule.instance.color.getValue().getRGB() : color);
    }

    @Redirect(method = "drawChat", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/FontRenderer;drawStringWithShadow(Ljava/lang/String;FFI)I"))
    private int drawString(FontRenderer fontRenderer, final String text, final float x, final float y, final int color) {
        return fontRenderer.drawString(text, x, y, color, ChatModule.instance.shadow.getValue());
    }
}