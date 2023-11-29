package club.aetherium.api.util.impl.general;

import club.aetherium.api.theme.AccentTheme;
import club.aetherium.api.util.Utility;
import club.aetherium.api.util.impl.math.MathUtil;
import club.aetherium.client.AetheriumClient;
import net.minecraft.client.renderer.GlStateManager;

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

    public static void setGLColor(Color color) {
        GlStateManager.color(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
    }

    public static Color transition(Color c1, Color c2, double prog) {
        double progress = prog>1?1:(prog<0?0:prog);
        int redDiff = c1.getRed() - c2.getRed();
        int greenDiff = c1.getGreen() - c2.getGreen();
        int blueDiff = c1.getBlue() - c2.getBlue();
        int alphaDiff = c1.getAlpha() - c2.getAlpha();
        int newRed = (int) (c2.getRed() + (redDiff * progress));
        int newGreen = (int) (c2.getGreen() + (greenDiff * progress));
        int newBlue = (int) (c2.getBlue() + (blueDiff * progress));
        int newAlpha = (int) (c2.getAlpha() + (alphaDiff * progress));
        return new Color(newRed, newGreen, newBlue, newAlpha);
    }
}