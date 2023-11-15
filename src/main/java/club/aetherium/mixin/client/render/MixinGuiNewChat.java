package club.aetherium.mixin.client.render;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.EventChat;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.IChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@Mixin(GuiNewChat.class)
public abstract class MixinGuiNewChat {
    @Inject(method = "printChatMessage", at = @At("HEAD"), cancellable = true)
    public void aetherium$printChatMessage(IChatComponent message, CallbackInfo ci) {
        EventChat event = new EventChat(message);
        
        Aetherium.INSTANCE.getBus().publish(event);
        
        if (event.getCancelled()) {
            ci.cancel();
        }
    }
}