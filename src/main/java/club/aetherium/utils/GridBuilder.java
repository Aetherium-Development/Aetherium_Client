package club.aetherium.utils;

import lombok.Getter;

/**
 * Class used to build a Grid layout.
 *
 * @author refactoring
 * @date 10-11-2023
 * @project Aetherium Client
 */
@Getter
public class GridBuilder {
    public float width;
    public float height;
    public float spacing;
    public int elementsInRow;
    public float offsetX;
    public float offsetY;
    public int index = 0;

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