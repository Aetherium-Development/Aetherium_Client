package club.aetherium.client.ui.framework.modern.layout.impl;

import club.aetherium.client.ui.framework.modern.Component;
import club.aetherium.client.ui.framework.modern.impl.Container;
import club.aetherium.client.ui.framework.modern.layout.Layout;

/**
 * @author refactoring
 */
public class FlowLayout extends Layout {
    private float spacing;
    private float curX = -1;

    public FlowLayout(float spacing) {
        this.spacing = spacing;
    }

    public void layout(Container container) {
        float mult = 0;

        for (Component child : container.getChildren()) {
            child.setY(child.getPrevY() + (mult * spacing));

            mult += (child.getHeight() / spacing);
            mult++;
        }
    }
}
