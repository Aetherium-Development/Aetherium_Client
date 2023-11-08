package club.aetherium.api.util.impl.render;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class PositionUtil {
    public static boolean isRectHovered(float x, float y, float width, float height, float mouseX, float mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public static boolean isWithinBounds(float position, float bounds, float range) {
        return position >= bounds - range && position <= bounds + range;
    }
}