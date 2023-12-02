package club.aetherium.client.ui.framework.modern.layout.impl;

import club.aetherium.client.ui.framework.modern.Component;
import club.aetherium.client.ui.framework.modern.impl.Container;
import club.aetherium.client.ui.framework.modern.layout.Layout;

/**
 * @author refactoring
 */
public class GridLayout extends Layout {
    private int columns;
    private float spacing;

    public GridLayout(int columns, float spacing) {
        this.columns = columns;
        this.spacing = spacing;
    }

    public void layout(Container container) {
        float currentX = container.getX();
        float currentY = container.getY();
        int col = 0;
        for (Component child : container.getChildren()) {
            child.setX(currentX);
            child.setY(currentY);
            currentX += child.getWidth() + spacing;

            col++;
            if (col == columns) {
                col = 0;
                currentX = container.getX();
                currentY += child.getHeight() + spacing;
            }
        }
    }
}