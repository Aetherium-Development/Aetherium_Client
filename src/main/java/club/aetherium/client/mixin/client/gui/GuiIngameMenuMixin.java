package club.aetherium.client.mixin.client.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 */
@Mixin(GuiIngameMenu.class)
public class GuiIngameMenuMixin extends GuiScreen {
    @Inject(method = {"initGui"}, at = { @At("TAIL") })
    private void onInit(CallbackInfo callbackInfo) {
        this.buttonList.add(new GuiButton(333, this.width / 2 - 100, this.height / 4 + 56, 200, 20, "Multiplayer"));
    }

    @Inject(method = {"actionPerformed"}, at = {@At("HEAD")}, cancellable = true)
    private void onButtonClicked(GuiButton button, CallbackInfo callbackInfo) {
        if (button.id == 333) {
            this.mc.displayGuiScreen(new GuiMultiplayer(this.mc.currentScreen));
            callbackInfo.cancel();
        }
    }
}
