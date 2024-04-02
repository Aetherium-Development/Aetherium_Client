package club.aetherium.api.util.impl.render;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;

import java.awt.*;

public class TextUtil {
    private static final FontRenderer font = Minecraft.getMinecraft().fontRendererObj;

    /**
     * Creates Scaled String
     */
    public static void drawScaledString(String text, int x, int y, Color color, float scale, boolean shadow){
        GlStateManager.pushMatrix();
        GlStateManager.scale(scale,scale,scale);
        font.drawString(text,x,y,color.getRGB(),shadow);
        GlStateManager.popMatrix();
    }
    /**
     * Creates Centered Scaled String
     */
    public static void drawCenteredScaledString(String text, float x, float y, Color color, float scale){
        GlStateManager.pushMatrix();
        GlStateManager.scale(scale, scale, scale);
        drawCenteredString(font, text, (int) (x / scale), (int) (y / scale), color.getRGB());
        GlStateManager.popMatrix();
    }

    public static void drawCenteredString(FontRenderer fontRendererIn, String text, int x, int y, int color) {
        fontRendererIn.drawStringWithShadow(text, (float)(x - fontRendererIn.getStringWidth(text) / 2), (float)y, color);
    }

    /**
     * Creates Scaled String <br>
     * (you can desort it)
     */
    public void drawScaledString(String text, int x,int y, int color, float scaleX, float scaleY, boolean shadow){
        GlStateManager.pushMatrix();
        GlStateManager.scale(scaleX,scaleY,scaleY); /* Text isn't 3d */
        font.drawString(text,x,y,color,shadow);
        GlStateManager.popMatrix();
    }
    /**
     * Creates Centered Scaled String <br>
     * (you can disort it) :)
     */
    public void drawCenteredScaledString(String text, int x,int y, int color, float scaleX, float scaleY){
        GlStateManager.pushMatrix();
        GlStateManager.scale(scaleX,scaleY,scaleY); /* Text isn't 3d */
        /* make draw centered string static after it you can delete this comment*/
        drawCenteredString(font, text, (int) (x / scaleX), (int) (y / scaleY), -1);
        GlStateManager.popMatrix();
    }
}