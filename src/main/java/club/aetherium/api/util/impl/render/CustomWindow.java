package club.aetherium.api.util.impl.render;

import lombok.Getter;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
@Getter
public class CustomWindow {
    private final float x, y, width, height;

    public CustomWindow(float width, float height) {
        this.x = (float) Display.getWidth() / 2 - width / 2;
        this.y = (float) Display.getHeight() / 2 - height / 2;
        this.width = width;
        this.height = height;
    }
}