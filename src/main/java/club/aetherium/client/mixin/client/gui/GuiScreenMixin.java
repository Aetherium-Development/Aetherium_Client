package club.aetherium.client.mixin.client.gui;

import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.MenuBlurModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.awt.*;

/**
 * @author refactoring
 */
@Mixin(GuiScreen.class)
public abstract class GuiScreenMixin extends Gui {
    @Shadow private Minecraft mc;

    @Shadow public int height;

    @Shadow public abstract void drawBackground(int p_146278_0_);

    @Shadow public int width;

    /**
     * @author refactoring
     * @reason why not
     */
    @Overwrite
    public void drawWorldBackground(int tint) {
        if (this.mc.theWorld != null) {
            if(AetheriumClient.getInstance().getModuleManager().getModule(MenuBlurModule.class).isEnabled()) {
                BlurShader.renderBlur(20f);
            }
            this.drawGradientRect(0, 0, this.width, this.height, new Color(0x61000000, true).getRGB(), new Color(0xEC000000, true).getRGB());
        } else {
            this.drawBackground(tint);
        }
    }
}
