package club.aetherium.client.mixin.client.gui;

import club.aetherium.client.ui.screen.MainMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;



/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Mixin(GuiMainMenu.class)
public class GuiMainMenuMixin {

    @Inject(method = "initGui", at = @At("HEAD"))
    public void injectInitGui(CallbackInfo ci) {
        Minecraft.getMinecraft().displayGuiScreen(new MainMenu());
    }
}
