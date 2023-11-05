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
        this.x = WindowUtil.getX();
        this.y = WindowUtil.getY();
        this.width = width;
        this.height = height;
    }
}