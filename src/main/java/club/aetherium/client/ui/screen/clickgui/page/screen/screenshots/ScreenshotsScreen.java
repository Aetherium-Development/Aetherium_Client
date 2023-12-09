package club.aetherium.client.ui.screen.clickgui.page.screen.screenshots;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicIconButton;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.BufferUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/**
 * @author refactoring
 */
public class ScreenshotsScreen extends UIScreen {
    private final ArrayList<String> screenshots = new ArrayList<String>();
    private File screenshotDir;
    private int prevScreenshots;
    private boolean close;
    private ResourceLocation image;
    private String selectedImage;
    private String prevSelectedImage;
    private int selected = 0;

    private BasicIconButton back = new BasicIconButton(IconHelper.arrow_left);
    private BasicIconButton next = new BasicIconButton(IconHelper.arrow_right);

    public ScreenshotsScreen() {
        this.mc = Minecraft.getMinecraft();

        screenshotDir = new File(Minecraft.getMinecraft().mcDataDir, "screenshots");

        if(!screenshotDir.exists()) {
            screenshotDir.mkdir();
        }
    }

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        reload();
        Window window = new Window(0,0);

        back.setWidth(32).setHeight(32);
        back.setX((int)window.getX() + 90);
        back.setY((int)window.getY() + (int)window.getHeight() - 90);
        next.setWidth(32).setHeight(32);
        next.setX((int)window.getX() + 120);
        next.setY((int)window.getY() + (int)window.getHeight() - 90);

        if(!screenshots.isEmpty()) {
            selectedImage = screenshots.get(selected);

            if(prevSelectedImage != selectedImage) {

                prevSelectedImage = selectedImage;

                try {
                    BufferedImage t = ImageIO.read(new File(screenshotDir, selectedImage));
                    DynamicTexture nibt = new DynamicTexture(t);

                    image = mc.getTextureManager().getDynamicTextureLocation("Image", nibt);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            if(image != null) {
                mc.getTextureManager().bindTexture(image);

                NanoVGHelper.getInstance().drawGLImage(window.getX() + 90f, window.getY() + 80f, window.getWidth() - 140f, window.getHeight() - 140f, 6);

                back.renderElement(mouseX, mouseY);
                next.renderElement(mouseX, mouseY);
            }
        } else {

        }
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        Window window = new Window(0,0);
        back.setWidth(32).setHeight(32);
        back.setX((int)window.getX() + 90);
        back.setY((int)window.getY() + (int)window.getHeight() - 90);
        next.setWidth(32).setHeight(32);
        next.setX((int)window.getX() + 120);
        next.setY((int)window.getY() + (int)window.getHeight() - 90);


        if(back.mouseInside(mouseX, mouseY)) {
            if(selected != 0) {
                selected--;
            }
        }

        if(next.mouseInside(mouseX, mouseY)) {
            if(selected < screenshots.size() - 1) {
                selected++;
            }
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }

    private void reload() {
        if(prevScreenshots != Objects.requireNonNull(screenshotDir.listFiles()).length) {

            prevScreenshots = Objects.requireNonNull(screenshotDir.listFiles()).length;

            screenshots.clear();

            FilenameFilter filter = (file, str) -> str.endsWith("png");

            File[] fileArray = screenshotDir.listFiles(filter);

            if(fileArray != null) {
                for (File f : fileArray) {
                    screenshots.add(f.getName());
                }
            }
        }
    }
}
