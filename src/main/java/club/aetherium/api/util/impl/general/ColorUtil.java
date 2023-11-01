package club.aetherium.api.util.impl.general;

import club.aetherium.api.util.Utility;

import java.awt.*;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class ColorUtil implements Utility {
    public static Color editAlpha(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

}