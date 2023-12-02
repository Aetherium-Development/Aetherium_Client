package club.aetherium.client.ui.framework.modern;

import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 */
@Getter @Setter
public abstract class Component {
    private float x, y, width, height;

    private int zIndex;

    public Component(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void render();

    public abstract void handleInput();

    public boolean isMouseOver(float mouseX, float mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}