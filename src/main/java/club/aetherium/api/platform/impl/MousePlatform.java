package club.aetherium.api.platform.impl;

import lombok.Getter;
import lombok.Setter;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class MousePlatform {
    private boolean blocked = false;

    public int getX() {
        return blocked ? 0 : Mouse.getX();
    }

    public int getY() {
        return blocked ? 0 : Display.getHeight() - Mouse.getY();
    }

    public int getRawY() {
        return blocked ? 0 : Mouse.getY();
    }

    public boolean isButtonDown(int button) {
        return !blocked && Mouse.isButtonDown(button);
    }
}