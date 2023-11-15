package club.aetherium.mixin.client.render;

import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiNewChat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@Mixin(GuiIngame.class)
public interface IMixinGuiIngame {
    @Accessor("persistantChatGUI") @Mutable
    void aetherium$setPersistantChatGUI(GuiNewChat screenBetterChat);
}