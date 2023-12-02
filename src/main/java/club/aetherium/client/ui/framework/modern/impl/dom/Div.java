package club.aetherium.client.ui.framework.modern.impl.dom;

import club.aetherium.client.ui.framework.modern.Component;
import club.aetherium.client.ui.framework.modern.impl.Container;
import club.aetherium.client.ui.framework.modern.layout.Layout;

/**
 * @author refactoring
 */
public class Div extends Container {
    private Layout layout;

    public Div(Layout layout, int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    @Override
    public void layout() {
        layout.layout(this);
    }
}