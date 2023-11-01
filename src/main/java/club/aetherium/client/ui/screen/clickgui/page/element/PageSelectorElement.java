package club.aetherium.client.ui.screen.clickgui.page.element;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import lombok.Getter;
import org.lwjgl.nanovg.NanoVG;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter
public class PageSelectorElement extends UIElement {
    private final Page parent;
    private SimpleAnimation animation = new SimpleAnimation(0);

    public PageSelectorElement(Page parent, int x, int y) {
        this.parent = parent;
        this.setX(x).setY(y).setWidth(40).setHeight(40);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary(), (int)animation.getValue()));
        NanoVGHelper.getInstance().drawIcon(parent.getIcon(), getX() + getWidth() / 2, getY() + getHeight() / 2, 20, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(PositionUtil.isRectHovered(getX(), getY(), getWidth(), getHeight(), mouseX, mouseY)) {
            AetheriumClient.getInstance().getClickGUI().setCurrentPage(parent);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}