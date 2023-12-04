
package club.aetherium.client.mixin.client.util;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.screenshots.ScreenshotsModule;
import club.aetherium.client.modules.player.screenshots.upload.ImageHost;
import club.aetherium.client.modules.player.screenshots.upload.ImgurImageHost;
import club.aetherium.client.modules.player.screenshots.upload.ScreenshotRunnable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.event.ClickEvent;
import net.minecraft.util.*;
import org.apache.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.IntBuffer;
import java.text.DateFormat;

/**
 * @author refactoring
 */
@Mixin(ScreenShotHelper.class)
public class ScreenShotHelperMixin {

    @Shadow
    private static DateFormat dateFormat;
    @Shadow
    private static IntBuffer pixelBuffer;
    @Shadow
    private static int[] pixelValues;


    private static IChatComponent original(File file, String gameDirectory, int screenshotName, int width, Framebuffer height) {
        try {
            File file2 = new File(file, "screenshots");
            file2.mkdir();
            if (OpenGlHelper.isFramebufferEnabled()) {
                screenshotName = height.framebufferTextureWidth;
                width = height.framebufferTextureHeight;
            }

            int i = screenshotName * width;
            if (pixelBuffer == null || pixelBuffer.capacity() < i) {
                pixelBuffer = BufferUtils.createIntBuffer(i);
                pixelValues = new int[i];
            }

            GL11.glPixelStorei(3333, 1);
            GL11.glPixelStorei(3317, 1);
            pixelBuffer.clear();
            if (OpenGlHelper.isFramebufferEnabled()) {
                GlStateManager.bindTexture(height.framebufferTexture);
                GL11.glGetTexImage(3553, 0, 32993, 33639, pixelBuffer);
            } else {
                GL11.glReadPixels(0, 0, screenshotName, width, 32993, 33639, pixelBuffer);
            }

            pixelBuffer.get(pixelValues);
            TextureUtil.processPixelValues(pixelValues, screenshotName, width);
            BufferedImage bufferedImage = null;
            if (OpenGlHelper.isFramebufferEnabled()) {
                bufferedImage = new BufferedImage(height.framebufferWidth, height.framebufferHeight, 1);
                int j = height.framebufferTextureHeight - height.framebufferHeight;

                for(int k = j; k < height.framebufferTextureHeight; ++k) {
                    for(int l = 0; l < height.framebufferWidth; ++l) {
                        bufferedImage.setRGB(l, k - j, pixelValues[k * height.framebufferTextureWidth + l]);
                    }
                }
            } else {
                bufferedImage = new BufferedImage(screenshotName, width, 1);
                bufferedImage.setRGB(0, 0, screenshotName, width, pixelValues, 0, screenshotName);
            }

            File file3;
            if (gameDirectory == null) {
                file3 = getTimestampedPNGFileForDirectory(file2);
            } else {
                file3 = new File(file2, gameDirectory);
            }

            ImageIO.write(bufferedImage, "png", file3);
            IChatComponent iChatComponent = new ChatComponentText(file3.getName());
            iChatComponent.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_FILE, file3.getAbsolutePath()));
            iChatComponent.getChatStyle().setUnderlined(true);
            return new ChatComponentTranslation("screenshot.success", new Object[]{iChatComponent});
        } catch (Exception var11) {
            return new ChatComponentTranslation("screenshot.failure", new Object[]{var11.getMessage()});
        }
    }

    /**
     * Saves a screenshot in the game directory with the given file name (or null to
     * generate a time-stamped name). Args: gameDirectory, fileName,
     * requestedWidthInPixels, requestedHeightInPixels, frameBuffer
     *
     * @author refactoring
     * @reason better screenshots
     */
    @Overwrite
    public static IChatComponent saveScreenshot(File gameDirectory, String screenshotName, int width, int height,
                                                Framebuffer buffer) {
        if (!AetheriumClient.getInstance().getModuleManager().getModule(ScreenshotsModule.class).isEnabled())
            return original(gameDirectory, screenshotName, width, height, buffer);

        Thread thread = new Thread(() -> {
            try {
                File file1 = new File(gameDirectory, "screenshots");
                file1.mkdir();
                int width1 = width, height1 = height;

                if (OpenGlHelper.isFramebufferEnabled()) {
                    width1 = buffer.framebufferTextureWidth;
                    height1 = buffer.framebufferTextureHeight;
                }

                int i = width1 * height1;

                if (pixelBuffer == null || pixelBuffer.capacity() < i) {
                    pixelBuffer = BufferUtils.createIntBuffer(i);
                    pixelValues = new int[i];
                }

                GL11.glPixelStorei(GL11.GL_PACK_ALIGNMENT, 1);
                GL11.glPixelStorei(GL11.GL_UNPACK_ALIGNMENT, 1);
                pixelBuffer.clear();

                if (OpenGlHelper.isFramebufferEnabled()) {
                    GlStateManager.bindTexture(buffer.framebufferTexture);
                    GL11.glGetTexImage(GL11.GL_TEXTURE_2D, 0, GL12.GL_BGRA, GL12.GL_UNSIGNED_INT_8_8_8_8_REV,
                            (IntBuffer) pixelBuffer);
                } else {
                    GL11.glReadPixels(0, 0, width1, height1, GL12.GL_BGRA, GL12.GL_UNSIGNED_INT_8_8_8_8_REV,
                            (IntBuffer) pixelBuffer);
                }

                pixelBuffer.get(pixelValues);
                TextureUtil.processPixelValues(pixelValues, width1, height1);
                BufferedImage bufferedimage = null;

                if (OpenGlHelper.isFramebufferEnabled()) {
                    bufferedimage = new BufferedImage(buffer.framebufferWidth, buffer.framebufferHeight, 1);
                    int j = buffer.framebufferTextureHeight - buffer.framebufferHeight;

                    for (int k = j; k < buffer.framebufferTextureHeight; ++k) {
                        for (int l = 0; l < buffer.framebufferWidth; ++l) {
                            bufferedimage.setRGB(l, k - j, pixelValues[k * buffer.framebufferTextureWidth + l]);
                        }
                    }
                } else {
                    bufferedimage = new BufferedImage(width1, height1, 1);
                    bufferedimage.setRGB(0, 0, width1, height1, pixelValues, 0, width1);
                }

                File file2;

                if (screenshotName == null) {
                    file2 = getTimestampedPNGFileForDirectory(file1);
                } else {
                    file2 = new File(file1, screenshotName);
                }
                final BufferedImage image = bufferedimage;
                try {
                    ImageIO.write(image, "png", (File) file2);
                    final ImageHost imageHost = new ImgurImageHost();
                    imageHost.upload(image, ImageHost.UPLOAD_METHOD.ANON, new String[0]);
                    final String link = imageHost.getLink();
                    final ChatComponentText linkChat = new ChatComponentText(
                            EnumChatFormatting.GREEN + "Uploaded screenshot! ["
                                    + EnumChatFormatting.UNDERLINE + link + "] ");
                    final ChatComponentText open = new ChatComponentText("[Open] ");
                    open.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, link));
                    linkChat.appendSibling(open);
                    Minecraft.getMinecraft().thePlayer.addChatMessage(linkChat);
                    ScreenshotRunnable.addToClipboard(link);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                IChatComponent ichatcomponent = new ChatComponentText(file2.getName());
                ichatcomponent.getChatStyle()
                        .setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_FILE, file2.getAbsolutePath()));
                ichatcomponent.getChatStyle().setUnderlined(Boolean.valueOf(true));
//                    return new ChatComponentTranslation("screenshot.success", new Object[]{ichatcomponent});
            } catch (Exception exception) {
                Minecraft.getMinecraft().thePlayer.addChatMessage(new ChatComponentText(String.format("Failed to upload screenshot: %s", exception.getMessage())));
//                    return new ChatComponentTranslation("screenshot.failure", new Object[]{exception.getMessage()});
            }
        });

        thread.start();
        return new ChatComponentText("Uploading screenshot...");
    }

    @Shadow
    private static File getTimestampedPNGFileForDirectory(File gameDirectory) {
        throw new AssertionError();
    }
}
