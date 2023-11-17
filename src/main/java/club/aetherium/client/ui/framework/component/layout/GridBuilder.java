package club.aetherium.client.ui.framework.component.layout;

import lombok.Getter;

/**
 * Class used to build a Grid layout.
 *
 * @author refactoring
 * @date 10-11-2023
 * @project aether
 */
@Getter
public class GridBuilder {
    private final float width;
    private final float height;
    private final float spacing;
    private final int elementsInRow;
    private float offsetX;
    private float offsetY;
    private int index = 0;

    /**
     * Creates a new GridBuilder.
     * @param width the width of the element
     * @param height the height of the element
     * @param spacing the spacing between elements
     */
    public GridBuilder(float width, float height, float spacing, int elementsInRow) {
        this.width = width;
        this.height = height;
        this.spacing = spacing;
        this.elementsInRow = elementsInRow;
        this.offsetX = 0;
        this.offsetY = 0;
    }

    /**
     * Increments the current element index.
     */
    public void increment() {
        offsetX += width + spacing;
        index++;
        if (index % elementsInRow == 0) {
            index = 0;
            offsetX = 0;
            offsetY += height + spacing;
        }
    }
}
