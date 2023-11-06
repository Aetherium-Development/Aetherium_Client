package club.aetherium.client.ui.screen.clickgui.page.screen.themes.elements;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.theme.AccentTheme;
import club.aetherium.api.theme.PrimaryTheme;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;

/**
 * @author refactoring
 * @date 05-11-2023
 * @project Aetherium_Client
 */
public class AccentThemeElement extends UIElement {
    private final AccentTheme parent;

    public AccentThemeElement(AccentTheme parent, float x, float y) {
        this.parent = parent;
        this.setX((int)x);
        this.setY((int)y);
        this.setWidth(120);
        this.setHeight(50);
    }


    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedGradient(getX(), getY(), getWidth(), getHeight(), 10, parent.getColor1(), parent.getColor2());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(this.mouseInside(mouseX, mouseY) && button == 0) {
            AetheriumClient.getInstance().getThemeManager().setAccentTheme(parent);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}