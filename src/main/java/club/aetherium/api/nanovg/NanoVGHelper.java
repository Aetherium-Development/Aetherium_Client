package club.aetherium.api.nanovg;

import club.aetherium.api.nanovg.asset.NanoVGAssetLoader;
import club.aetherium.api.nanovg.scissor.Scissor;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.io.IOUtil;
import club.aetherium.client.AetheriumClient;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVGGL2;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.LongConsumer;

import static org.lwjgl.nanovg.NanoVG.*;
import static org.lwjgl.nanovg.NanoVGGL2.*;
import static org.lwjgl.opengl.GL11.*;

/**
 * Helper class for performing NanoVG functions
 * ex. for drawing shapes, images, text, etc.
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter
public class NanoVGHelper {
    private long vg = -1;
    @Getter private static final NanoVGHelper instance = new NanoVGHelper();

    private final HashMap<String, ByteBuffer> fonts = new HashMap<>();

    private final ArrayList<ArrayList<Scissor>> previousScissors = new ArrayList<>();
    private ArrayList<Scissor> scissors = new ArrayList<>();

    public void create(int flags) {
        vg = nvgCreate(flags);

        if(vg == -1) {
            throw new RuntimeException("Failed to create NanoVG context");
        }
    }

    public void render(LongConsumer consumer) {
        if(vg == -1) {
            create(NanoVGGL2.NVG_ANTIALIAS | NanoVGGL2.NVG_STENCIL_STROKES | NanoVGGL2.NVG_DEBUG);
        }

        NanoVGWrapper.startFrame();
        consumer.accept(vg);
        NanoVGWrapper.endFrame();
    }

    public NVGColor color(Color col) {
        NVGColor color = NVGColor.calloc();
        nvgRGBA((byte)col.getRed(), (byte)col.getGreen(), (byte)col.getBlue(), (byte)col.getAlpha(), color);
        return color;
    }

    public void drawRect(float x, float y, float w, float h, Color color) {
        nvgBeginPath(vg);
        nvgRect(vg, x, y, w, h);
        nvgFillColor(vg, color(color));
        nvgFill(vg);
    }


    public void drawRoundedRect(float x, float y, float w, float h, float r, Color color) {
        nvgBeginPath(vg);
        nvgRoundedRect(vg, x, y, w, h, r);
        nvgFillColor(vg, color(color));
        nvgFill(vg);
    }


    public void drawRoundedRect(float x, float y, float w, float h, float r, int color) {
        nvgBeginPath(vg);
        nvgRoundedRect(vg, x, y, w, h, r);
        nvgFillColor(vg, color(new Color(color, true)));
        nvgFill(vg);
    }


    public void drawRect(float x, float y, float w, float h, int color) {
        nvgBeginPath(vg);
        nvgRect(vg, x, y, w, h);
        nvgFillColor(vg, color(new Color(color, true)));
        nvgFill(vg);
    }


    public void sdrawRoundedRect(float x, float y, float w, float h, float r, int color) {
        ScaledResolution res = new ScaledResolution(Minecraft.getMinecraft());
        nvgBeginPath(vg);
        nvgRoundedRect(vg, x * res.getScaleFactor(), y * res.getScaleFactor(), w * res.getScaleFactor(), h * res.getScaleFactor(), r * res.getScaleFactor());
        nvgFillColor(vg, color(new Color(color, true)));
        nvgFill(vg);
    }

    public void sdrawStrokedRound(float x, float y, float w, float h, float r, float wr, int color) {
        ScaledResolution res = new ScaledResolution(Minecraft.getMinecraft());
        nvgBeginPath(vg);
        nvgRoundedRect(vg, x * res.getScaleFactor(), y * res.getScaleFactor(), w * res.getScaleFactor(), h * res.getScaleFactor(), r * res.getScaleFactor());
        nvgStrokeColor(vg, color(new Color(color, true)));
        nvgStrokeWidth(vg, wr);
        nvgStroke(vg);
    }

    public void sdrawRect(float x, float y, float w, float h, int color) {
        ScaledResolution res = new ScaledResolution(Minecraft.getMinecraft());
        nvgBeginPath(vg);
        nvgRect(vg, x * res.getScaleFactor(), y * res.getScaleFactor(), w * res.getScaleFactor(), h * res.getScaleFactor());
        nvgFillColor(vg, color(new Color(color, true)));
        nvgFill(vg);
    }

    public void drawTooltip(String tooltipString, float mouseX, float mouseY) {
        drawString(FontStorage.MEDIUM, tooltipString, mouseX + 15, mouseY + 15, 25f, NVG_ALIGN_LEFT | NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    public void drawRoundedGradient(float x, float y, float w, float h, float r, Color lC, Color rC) {
        nvgBeginPath(vg);
        NVGPaint paint = NVGPaint.calloc();
        nvgLinearGradient(vg, x, y, x + w, y + h, color(lC), color(rC), paint);
        nvgRoundedRect(vg, x, y, w, h, r);
        nvgFillPaint(vg, paint);
        nvgFill(vg);
    }

    public void upToDownGradient(float x, float y, float w, float h, float r, Color lC, Color rC) {
        nvgBeginPath(vg);
        NVGPaint paint = NVGPaint.calloc();
        nvgLinearGradient(vg, x, y, x, y + h, color(lC), color(rC), paint);
        nvgRoundedRect(vg, x, y, w, h, r);
        nvgFillPaint(vg, paint);
        nvgFill(vg);
    }


    public void drawDropShadow(float x, float y, float width, float height, float radius, float blur, float spread, int alpha) {
        try (NVGPaint paint = NVGPaint.calloc()) {
            nvgBoxGradient(vg, x - spread, y - spread, width + spread * 2, height + spread * 2, radius, blur, color(new Color(0, 0, 0, alpha)), color(new Color(0x00000000, true)), paint);
            nvgBeginPath(vg);
            nvgRect(vg, x - 50, y - 50, width + 100, height + 100);
            nvgRoundedRect(vg, x, y, width, height, radius);
            nvgPathWinding(vg, NVG_HOLE);
            nvgFillPaint(vg, paint);
            nvgFill(vg);
        }
    }

    public void drawHSBBox(float x, float y, float w, float h, float r, Color c) {
        drawRoundedGradient(x, y, w, h, r, Color.WHITE, c);
        NVGPaint paint = NVGPaint.calloc();
        nvgLinearGradient(vg, x, y, x, y + h, color(new Color(0, 0, 0, 0)), color(Color.BLACK), paint);
        nvgFillPaint(vg, paint);
        nvgBeginPath(vg);
        nvgRoundedRect(vg, x, y, w, h, r);
        nvgFill(vg);
        nvgBeginPath(vg);
        nvgRoundedRect(vg, x, y, w, h, r);
        nvgStrokeColor(vg, color(
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary(), 190)));
        nvgStrokeWidth(vg, 2.0F);
        nvgStroke(vg);
    }

    public void drawStrokedRound(float x, float y, float w, float h, float r, Color c) {
        nvgBeginPath(vg);
        nvgRoundedRect(vg, x, y, w, h, r);
        nvgStrokeColor(vg, color(c));
        nvgStrokeWidth(vg, 2.0F);
        nvgStroke(vg);
    }

    public float getStringWidth(ResourceLocation font, float size, String text) {
        float[] floats = new float[4];
        nvgFontFace(vg, font.getResourcePath());
        nvgFontSize(vg, size);
        return nvgTextBounds(vg, 0, 0, text, floats);
    }

    public void drawImage(ResourceLocation path, float x, float y, float w, float h, float r) {
        try {
            if (NanoVGAssetLoader.loadImageAsset(path) != -1) {
                NVGPaint imagePaint = NVGPaint.calloc();
                int image = NanoVGAssetLoader.loadImageAsset(path);
                nvgBeginPath(vg);
                nvgImagePattern(vg, x, y, w, h, 0, image, 1, imagePaint);
                nvgRoundedRect(vg, x, y, w, h, r);
                nvgFillPaint(vg, imagePaint);
                nvgFill(vg);
                imagePaint.free();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void drawImageCustomCoords(ResourceLocation path, float x, float y, float w, float h,
                          float sx, float sy, float sw, float sh, float r) {
        try {
            int image = NanoVGAssetLoader.loadImageAsset(path);
            if (image != -1) {
                NVGPaint imagePaint = NVGPaint.calloc();

                // Set up the source rectangle in the image
                float imgX = sx / w;
                float imgY = sy / h;
                float imgW = sw / w;
                float imgH = sh / h;

                nvgBeginPath(vg);
                nvgImagePattern(vg, x, y, w, h, 0, image, 1, imagePaint);
                nvgRoundedRect(vg, x, y, w, h, r);
                nvgFillPaint(vg, imagePaint);

                // Set the source rectangle for the image
                nvgScissor(vg, x, y, w, h);
                nvgIntersectScissor(vg, x, y, w, h);

                nvgFill(vg);

                // Reset the scissor to the entire viewport
                nvgResetScissor(vg);

                imagePaint.free();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void drawGLImage(float x, float y, float w, float h, float r) {
        int im = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);

        try {
            if (NanoVGAssetLoader.loadGL(im, w, h) != -1) {
                NVGPaint imagePaint = NVGPaint.calloc();
                int image = NanoVGAssetLoader.loadGL(im, w, h);
                nvgBeginPath(vg);
                nvgImagePattern(vg, x, y, w, h, 0, image, 1, imagePaint);
                nvgRoundedRect(vg, x, y, w, h, r);
                nvgFillPaint(vg, imagePaint);
                nvgFill(vg);
                imagePaint.free();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void drawImage(BufferedImage path, String id, float x, float y, float w, float h, float r) {
        try {
            if (NanoVGAssetLoader.loadBufferedImage(path, id) != -1) {
                NVGPaint imagePaint = NVGPaint.calloc();
                int image = NanoVGAssetLoader.loadBufferedImage(path, id);
                nvgBeginPath(vg);
                nvgImagePattern(vg, x, y, w, h, 0, image, 1, imagePaint);
                nvgRoundedRect(vg, x, y, w, h, r);
                nvgFillPaint(vg, imagePaint);
                nvgFill(vg);
                imagePaint.free();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void drawVariedRoundedRect(float x, float y, float w, float h, float r1, float r2, float r3, float r4, Color color) {
        nvgBeginPath(vg);
        nvgRoundedRectVarying(vg, x, y, w, h, r1, r2, r3, r4);
        nvgFillColor(vg, color(color));
        nvgFill(vg);
    }

    public void initFont(ResourceLocation font) throws IOException {
        ByteBuffer buff = IOUtil.getResourceBytes(font, 1024);
        nvgCreateFontMem(vg, font.getResourcePath(), buff, 0);
        fonts.put(font.getResourcePath(), buff);
    }

    public void drawString(ResourceLocation font, String text, float x, float y, float size, int alignment, Color color) {
        if(!fonts.containsKey(font.getResourcePath())) {
            try {
                initFont(font);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        nvgTextAlign(vg, alignment);
        nvgFontFace(vg, font.getResourcePath());
        nvgFontSize(vg, size);
        nvgFillColor(vg, color(color));
        nvgText(vg, x, y, text);
    }


    public void sdrawString(ResourceLocation font, String text, float x, float y, float size, int alignment, Color color) {
        if(!fonts.containsKey(font.getResourcePath())) {
            try {
                initFont(font);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        nvgTextAlign(vg, alignment);
        nvgFontFace(vg, font.getResourcePath());
        nvgFontSize(vg, size);
        nvgFillColor(vg, color(color));
        nvgText(vg, x, y, text);
    }

    public static class Alignment {
        public static int CENTER = NVG_ALIGN_CENTER | NVG_ALIGN_MIDDLE;
        public static int LT = NVG_ALIGN_TOP | NVG_ALIGN_LEFT;
        public static int RT = NVG_ALIGN_RIGHT | NVG_ALIGN_LEFT;
        public static int LB = NVG_ALIGN_TOP | NVG_ALIGN_BOTTOM;
        public static int RB = NVG_ALIGN_RIGHT | NVG_ALIGN_BOTTOM;
    }

    public void drawString(ResourceLocation font, String text, float x, float y, float size, int alignment, int color) {
        if(!fonts.containsKey(font.getResourcePath())) {
            try {
                initFont(font);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        nvgTextAlign(vg, alignment);
        nvgFontFace(vg, font.getResourcePath());
        nvgFontSize(vg, size);
        nvgFillColor(vg, color(new Color(color, true)));
        nvgText(vg, x, y, text);
    }

    public void drawIcon(String text, float x, float y, float size, Color color) {
        if(!fonts.containsKey(FontStorage.LINE_AWESOME.getResourcePath())) {
            try {
                initFont(FontStorage.LINE_AWESOME);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        nvgTextAlign(vg, NVG_ALIGN_CENTER | NVG_ALIGN_MIDDLE);
        nvgFontFace(vg, FontStorage.LINE_AWESOME.getResourcePath());
        nvgFontSize(vg, size);
        nvgFillColor(vg, color(color));
        nvgText(vg, x, y, text);
    }

    /**
     * Adds and applies a scissor rectangle to the list of scissor rectangles.
     *
     * @param x      The x coordinate of the scissor rectangle.
     * @param y      The y coordinate of the scissor rectangle.
     * @param width  The width of the scissor rectangle.
     * @param height The height of the scissor rectangle.
     * @return The scissor rectangle.
     */
    public Scissor scissor(float x, float y, float width, float height) {
        Scissor scissor = new Scissor(x, y, width, height);
        if (scissors.contains(scissor)) return scissor;
        scissors.add(scissor);
        applyScissors();
        return scissor;
    }

    /**
     * Resets the scissor rectangle provided.
     *
     * @param scissor The scissor rectangle to reset.
     */
    public void resetScissor(Scissor scissor) {
        if (scissors.contains(scissor)) {
            scissors.remove(scissor);
            applyScissors();
        }
    }

    /**
     * Clear all scissor rectangles.
     */
    public void clearScissors() {
        scissors.clear();
        nvgResetScissor(vg);
    }

    /**
     * Save the current scissors
     */
    public void save() {
        previousScissors.add(new ArrayList<>(scissors));
    }

    /**
     * Restore the scissors from the last save
     */
    public void restore() {
        scissors = previousScissors.remove(0);
        applyScissors();
    }

    private void applyScissors() {
        nvgResetScissor(vg);
        if (scissors.size() == 0) return;
        Scissor finalScissor = getFinalScissor(scissors);
        nvgScissor(vg, finalScissor.x, finalScissor.y, finalScissor.width, finalScissor.height);
    }

    private Scissor getFinalScissor(ArrayList<Scissor> scissors) {
        Scissor finalScissor = new Scissor(scissors.get(0));
        for (int i = 1; i < scissors.size(); i++) {
            Scissor scissor = scissors.get(i);
            float rightX = Math.min(scissor.x + scissor.width, finalScissor.x + finalScissor.width);
            float rightY = Math.min(scissor.y + scissor.height, finalScissor.y + finalScissor.height);
            finalScissor.x = Math.max(finalScissor.x, scissor.x);
            finalScissor.y = Math.max(finalScissor.y, scissor.y);
            finalScissor.width = rightX - finalScissor.x;
            finalScissor.height = rightY - finalScissor.y;
        }
        return finalScissor;
    }
}