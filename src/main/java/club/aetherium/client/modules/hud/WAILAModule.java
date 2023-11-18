package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.module.pos.Bounding;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Blur2D;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "W.A.I.L.A.", description = "What am I looking at?")
public class WAILAModule extends Module {
    private String text = "";

    @Subscribe
    public void render2D(Render2D event) {
        
    }

    @Subscribe
    public void onBlur(Blur2D event) {
        Bounding bounding = getBounding();

        getBounding().setW(170);

        if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Modern Font").getValue()) {
            if (bounding.getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText() + 30)) {
                bounding.setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText()) + 30);
            }
        } else {
            if (bounding.getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText() + 30)) {
                bounding.setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText()) + 80);
            }
        }
        float scaleFactor = 1;
        int x = (int) ((getBounding().getX()) / scaleFactor);
        int y = (int) ((getBounding().getY()) / scaleFactor);
        int width = (int) (getBounding().getW() / scaleFactor);
        int height = (int) (getBounding().getH() / scaleFactor);
        GlStateManager.pushMatrix();
        ScaledResolution window = new ScaledResolution(mc);
        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
        Gui.drawRect(x, y, x + width, y + height, AetheriumClient.getInstance().getSettings().getColorSetting("Mods Background").getValue().getRGB());
        GlStateManager.popMatrix();
    }
}