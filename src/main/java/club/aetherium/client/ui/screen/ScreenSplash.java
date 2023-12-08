package club.aetherium.client.ui.screen;

import java.awt.Color;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.GLUtil;
import club.aetherium.api.util.impl.render.RenderUtil;
import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.client.AetheriumClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

public class ScreenSplash {
    private static float progress = 0;
    private static final float MAX_PROGRESS = 27;
    private static String currentMessage = "";

    public static void update() {
        onRender(Minecraft.getMinecraft().getTextureManager());
    }

    public static void onRender(TextureManager textureManager) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.getMinecraft());
        int scaleFactor = scaledResolution.getScaleFactor();
        Framebuffer framebuffer = new Framebuffer(scaledResolution.getScaledWidth() * scaleFactor, scaledResolution.getScaledHeight() * scaleFactor, true);
        framebuffer.bindFramebuffer(false);

        setupOpenGL(scaledResolution);

        NanoVGHelper.getInstance().render(vg -> drawComponents(textureManager));

        framebuffer.unbindFramebuffer();
        framebuffer.framebufferRender(scaledResolution.getScaledWidth() * scaleFactor, scaledResolution.getScaledHeight() * scaleFactor);

        cleanupOpenGL();
    }

    private static void setupOpenGL(ScaledResolution scaledResolution) {
        GlStateManager.matrixMode(GL11.GL_PROJECTION);
        GlStateManager.loadIdentity();
        GlStateManager.ortho(0.0D, scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), 0.0D, 1000.0D, 3000.0D);
        GlStateManager.matrixMode(GL11.GL_MODELVIEW);
        GlStateManager.loadIdentity();
        GlStateManager.translate(0.0F, 0.0F, -2000.0F);
        GlStateManager.disableLighting();
        GlStateManager.disableFog();
        GlStateManager.disableDepth();
        GlStateManager.enableTexture2D();

        GlStateManager.resetColor();
        GlStateManager.color(1f, 1f, 1f, 1f);
    }

    private static void drawComponents(TextureManager textureManager) {
        int offsetX = 250;
        int offsetY = -40;

        NanoVGHelper.getInstance().drawRoundedRect(0, 0, Display.getWidth(), Display.getHeight(), 0, new Color(24, 24, 24));
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg_1.jpg"), 0, 0, Display.getWidth(), Display.getHeight(), 0);
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Aetherium", Display.getWidth() / 2 - offsetX, Display.getHeight() / 2 - offsetY - 70, 97, NanoVGHelper.Alignment.LB, Color.WHITE);
        NanoVGHelper.getInstance().drawRoundedRect(Display.getWidth() / 2 - offsetX, Display.getHeight() / 2 - offsetY + 15, offsetX * 2, 10, 5, new Color(12, 12, 12));
        NanoVGHelper.getInstance().drawRoundedGradient(Display.getWidth() / 2 - offsetX, Display.getHeight() / 2 - offsetY + 15, (progress /= MAX_PROGRESS) * (offsetX * 2), 10, 5, new Color(255, 255, 255, 137), new Color(255, 255, 255));
        NanoVGHelper.getInstance().drawString(FontStorage.BOLD, currentMessage.toLowerCase(), 10, Display.getHeight() - 10, 20, NanoVG.NVG_ALIGN_BOTTOM | NanoVG.NVG_ALIGN_LEFT, new Color(255, 255, 255, 120));
    }


    private static void cleanupOpenGL() {
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(GL11.GL_GREATER, 0.1F);

        Minecraft.getMinecraft().updateDisplay();
    }

    public static void setProgress(int newProgress, String newMessage) {
        progress = newProgress;
        currentMessage = newMessage;
        update();
    }
}
