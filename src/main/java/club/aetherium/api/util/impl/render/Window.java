package club.aetherium.api.util.impl.render;

import lombok.Getter;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter
public class Window {
    private float x, y, width, height;

    public Window(float width, float height) {
        this.x = (Display.getWidth() / 2) - (515);
        this.y = (Display.getHeight() / 2) - (300);
        this.width = 1030;
        this.height = 600;
    }
}