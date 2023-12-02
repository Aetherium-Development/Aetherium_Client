package club.aetherium.client.ui.framework.modern.layout.impl;

import club.aetherium.client.ui.framework.modern.Component;
import club.aetherium.client.ui.framework.modern.impl.Container;
import club.aetherium.client.ui.framework.modern.layout.Layout;

/**
 * @author refactoring
 */
public class RowLayout extends Layout {

    private float spacing;

    public RowLayout(float spacing) {
        this.spacing = spacing;
    }

    @Override
    public void layout(Container container) {
        float currentX = container.getX();
        float currentY = container.getY();
        for (Component child : container.getChildren()) {
            child.setX(currentX);
            child.setY(currentY);
            currentY += child.getHeight() + spacing;
        }
    }
}
