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
    @Getter @Setter private static float x = Display.getWidth() / 2 - 1100 / 2, y = Display.getHeight() / 2 - 600 / 2;
    @Getter @Setter private static float oX, oY;
}