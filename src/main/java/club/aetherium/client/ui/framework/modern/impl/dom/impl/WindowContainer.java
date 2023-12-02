package club.aetherium.client.ui.framework.modern.impl.dom.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.client.ui.framework.modern.color.InterfaceColor;
import club.aetherium.client.ui.framework.modern.impl.dom.Div;
import club.aetherium.client.ui.framework.modern.layout.Layout;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 */
public class WindowContainer extends Div {
    public WindowContainer(Layout layout, float width, float height) {
        super(layout, Display.getWidth() / 2 - width / 2, Display.getHeight() / 2 - height / 2, width, height);
    }

    @Override
    public void render() {
        NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10, InterfaceColor.GRAY_800);
        super.render();
    }
}
