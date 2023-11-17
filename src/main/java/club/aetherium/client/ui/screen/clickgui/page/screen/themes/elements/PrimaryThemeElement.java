package club.aetherium.client.ui.screen.clickgui.page.screen.themes.elements;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.theme.PrimaryTheme;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import org.lwjgl.nanovg.NanoVG;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
public class PrimaryThemeElement extends UIElement {
    private final PrimaryTheme parent;

    public PrimaryThemeElement(PrimaryTheme parent, float x, float y) {
        this.parent = parent;
        this.setX((int)x);
        this.setY((int)y);
        this.setWidth(150);
        this.setHeight(90);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedGradient(getX(), getY(), getWidth(), getHeight(), 10, parent.getPrimary(), parent.getSecondary());
        long vg = NanoVGWrapper.getVg();
        NanoVG.nvgBeginPath(vg);
        NanoVG.nvgRoundedRect(vg, x, y, width, height, 10);
        NanoVG.nvgStrokeColor(vg, NanoVGHelper.getInstance().color(
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary(), 190)));
        NanoVG.nvgStrokeWidth(vg, 2.0F);
        NanoVG.nvgStroke(vg);
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(this.mouseInside(mouseX, mouseY) && button == 0) {
            AetheriumClient.getInstance().getThemeManager().setPrimaryTheme(parent);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}