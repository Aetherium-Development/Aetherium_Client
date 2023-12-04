package club.aetherium.client.mixin.client.gui;

import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiNewChat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@Mixin(GuiIngame.class)
public interface IGuiIngameMixin {
    @Accessor("persistantChatGUI") @Mutable
    void setPersistantChatGUI(GuiNewChat persistantChatGUI);
}