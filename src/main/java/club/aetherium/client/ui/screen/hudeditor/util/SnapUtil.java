package club.aetherium.client.ui.screen.hudeditor.util;

/**
 * @author refactoring
 * @date 05-11-2023
 * @project Aetherium_Client
 */
public class SnapUtil {
    public static boolean isInside(float position, float threshold) {
        return Math.abs(position) < threshold;
    }

}