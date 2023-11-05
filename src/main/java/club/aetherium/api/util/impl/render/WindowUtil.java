package club.aetherium.api.util.impl.render;

import lombok.Getter;
import lombok.Setter;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 * @date 05-11-2023
 * @project Aetherium_Client
 */
public class WindowUtil {
    @Getter @Setter private static float x = Display.getWidth() / 2 - 900 / 2, y = Display.getHeight() / 2 - 500 / 2;
    @Getter @Setter private static float oX, oY;
}