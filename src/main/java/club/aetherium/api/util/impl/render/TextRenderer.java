package club.aetherium.api.util.impl.render;

import club.aetherium.api.util.Utility;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import sun.font.FontLineMetrics;

import java.awt.*;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class TextRenderer implements Utility {
    public static void drawString(String text, float x, float y, float size, Color color) {
        if (y % 0.5F == 0)
        {
            y += 0.1F;
        }

        float scale = size / 8;
        GlStateManager.pushMatrix();
        ScaledResolution window = new ScaledResolution(mc);
        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
        GlStateManager.scale(scale, scale, size);
        x /= scale;
        y /= scale;
        mc.fontRendererObj.drawString(text, (int)x - mc.fontRendererObj.getStringWidth(text) / 2, (int)y - mc.fontRendererObj.FONT_HEIGHT / 2, color.getRGB());
        GlStateManager.popMatrix();
        GlStateManager.color(1, 1, 1, 1);
    }

    public static void drawUncentered(String text, float x, float y, float size, Color color) {
        if (y % 0.5F == 0)
        {
            y += 0.1F;
        }

        float scale = size / 8;
        GlStateManager.pushMatrix();
        ScaledResolution window = new ScaledResolution(mc);
        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
        GlStateManager.scale(scale, scale, size);
        x /= scale;
        y /= scale;
        mc.fontRendererObj.drawString(text, (int)x, (int)y - mc.fontRendererObj.FONT_HEIGHT / 2, color.getRGB());
        GlStateManager.popMatrix();
        GlStateManager.color(1, 1, 1, 1);
    }

    public static int getStringWidth(String text, float size) {
        float scale = size / 8;
        GlStateManager.pushMatrix();
        ScaledResolution window = new ScaledResolution(mc);
        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
        GlStateManager.scale(scale, scale, size);
        int f = mc.fontRendererObj.getStringWidth(text);
        GlStateManager.popMatrix();
        return f;
    }

    public static void drawStringWithShadow(String text, float x, float y, float size, Color color) {
        if (y % 0.5F == 0)
        {
            y += 0.1F;
        }

        float scale = size / 8;
        GlStateManager.pushMatrix();
        ScaledResolution window = new ScaledResolution(mc);
        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
        GlStateManager.scale(scale, scale, size);
        x /= scale;
        y /= scale;
        mc.fontRendererObj.drawString(text, (int)x - mc.fontRendererObj.getStringWidth(text) / 2, (int)y - mc.fontRendererObj.FONT_HEIGHT / 2, color.getRGB(), true);
        GlStateManager.popMatrix();
        GlStateManager.color(1, 1, 1, 1);
    }

    public static void drawChromaString(String text, float x, float y, float size, boolean shadow)
    {
        if (y % 0.5F == 0)
        {
            y += 0.1F;
        }

        float scale = size / 8;
        GlStateManager.pushMatrix();
        ScaledResolution window = new ScaledResolution(mc);
        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
        GlStateManager.scale(scale, scale, size);
        x /= scale;
        y /= scale;
        drawChroma(text, (int)x - mc.fontRendererObj.getStringWidth(text) / 2, (int)y - mc.fontRendererObj.FONT_HEIGHT / 2, shadow);
        GlStateManager.popMatrix();
        GlStateManager.color(1, 1, 1, 1);
    }

    private static void drawChroma(String string, float x, float y, boolean shadow) {
        float xTmp = x;
        for (char textChar : string.toCharArray()) {
            long l = (long) (System.currentTimeMillis() - ((xTmp * 10 - y * 10)));
            int i = Color.HSBtoRGB(l % (int) 2000.0F / 2000.0F, 0.8F, 0.8F);
            String tmp = String.valueOf(textChar);
            mc.fontRendererObj.drawString(tmp, xTmp, y, i, shadow);
            xTmp += mc.fontRendererObj.getCharWidth(textChar);
        }
    }
}