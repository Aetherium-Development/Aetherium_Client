package club.aetherium.client.ui.screen;

import club.aetherium.api.module.Module;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.platform.Platform;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

import java.awt.*;

/**
 * @author refactoring
 */
public class ScreenEditHud extends UIScreen {
    private static final float SNAP_THRESHOLD = 8.0F;
    private SimpleAnimation open = new SimpleAnimation(0);
    private SimpleAnimation open1 = new SimpleAnimation(0);
    public static final int HOVER_COLOR = (new Color(232, 0, 255, 200)).getRGB();
    private Draggable dragging;

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        float setX;
        float setY;


        if (this.dragging != null) {
            setX = (float)Display.getWidth();
            setY = (float)Display.getHeight();
            NanoVGHelper.getInstance().drawRect(0.0F, 3.0F, setX, 2.0F, Color.BLACK);
            NanoVGHelper.getInstance().drawRect(3.0F, 0.0F, 2.0F, setY, Color.BLACK);
            NanoVGHelper.getInstance().drawRect(setX - 4.0f, 0, 2.0f, setY, Color.BLACK);
            NanoVGHelper.getInstance().drawRect(0, setY - 4.0f, setX, 2.0f, Color.BLACK);
        }

        NanoVG.nvgGlobalAlpha(NanoVGWrapper.getVg(), open.getValue());
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/logo.png"), Display.getWidth() / 2 - 64, Display.getHeight() / 2 - 60 + open1.getValue(), 128, 120,0);
        NanoVG.nvgGlobalAlpha(NanoVGWrapper.getVg(), 1);
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Aetherium Client", Display.getWidth() / 2, Display.getHeight() / 2 + 50, 30f, NanoVGHelper.Alignment.CENTER, -1);

        open.setAnimation(1, 16);
        open1.setAnimation(-14, 16);

        for (Module module : AetheriumClient.getInstance().getModuleManager().getEnabledModules()) {
            if(module.isHud()) {
                GL11.glPushMatrix();
                boolean mouseOver = this.isMouseOver(module, Platform.getMouse().getX(), Platform.getMouse().getY());
                NanoVGHelper.getInstance().drawStrokedRound(module.getBounding().getX(), module.getBounding().getY(), module.getBounding().getW(), module.getBounding().getH(), 0.0F, mouseOver ? new Color(40, 215, 184, 255) : new Color(0, 0, 0, 120));
                GL11.glPopMatrix();
            }
        }

        if (this.dragging != null) {
            setX = mouseX - this.dragging.x;
            setY = mouseY - this.dragging.y;

            float height = this.dragging.module.getBounding().getH();
            float width = this.dragging.module.getBounding().getW();
            if (setX < 2.0F) {
                setX = 2.0F;
            } else if (setX + width > (Display.getWidth() - 3)) {
                setX = (Display.getWidth() - width - 3);
            }

            if (setY < 2.0F) {
                setY = 2.0F;
            } else if (setY + height > (Display.getHeight() - 3)) {
                setY = (Display.getHeight() - height - 3);
            }


            this.dragging.module.getBounding().setX(setX);
            this.dragging.module.getBounding().setY(setY);

            for (Module module : AetheriumClient.getInstance().getModuleManager().getEnabledModules()) {
                if (module != this.dragging.module && module.isHud() && module.getBounding().getW() != 0 && module.getBounding().getH() != 0) {
                    float minToMinX = module.getBounding().getX() - dragging.module.getBounding().getX();
                    float maxToMaxX = module.getBounding().getX() + module.getBounding().getW() - (dragging.module.getBounding().getX() + dragging.module.getBounding().getW());
                    float maxToMinX = module.getBounding().getX() + module.getBounding().getW() - dragging.module.getBounding().getX();
                    float minToMaxX = module.getBounding().getX() - (dragging.module.getBounding().getX() + dragging.module.getBounding().getW());
                    float minToMinY = module.getBounding().getY() - dragging.module.getBounding().getY();
                    float maxToMaxY = module.getBounding().getY() + module.getBounding().getH() - (dragging.module.getBounding().getY() + dragging.module.getBounding().getH());
                    float maxToMinY = module.getBounding().getY() + module.getBounding().getH() - dragging.module.getBounding().getY();
                    float minToMaxY = module.getBounding().getY() - (dragging.module.getBounding().getY() + dragging.module.getBounding().getH());

                    float[] distancesX = new float[]{ minToMinX, maxToMaxX, minToMaxX, maxToMinX };
                    float[] distancesY = new float[]{minToMinY, maxToMaxY, minToMaxY, maxToMinY};

                    for (int i = 0; i < distancesX.length; i++) {
                        snapAndDraw(distancesX[i], dragging.module.getBounding().getX(), true);
                        snapAndDraw(distancesY[i], dragging.module.getBounding().getY(), false);
                    }
                }
            }
        }
    }

    private void snapAndDraw(float value, float offset, boolean isXAxis) {
        if (value >= -SNAP_THRESHOLD && value <= SNAP_THRESHOLD) {
            if (isXAxis) {
                dragging.module.getBounding().setX(dragging.module.getBounding().getX() + value);
                NanoVGHelper.getInstance().drawRect(offset, 0, 2.0f, Display.getHeight(), HOVER_COLOR);
            } else {
                dragging.module.getBounding().setY(dragging.module.getBounding().getY() + value);
                NanoVGHelper.getInstance().drawRect(0, offset, Display.getWidth(), 2, HOVER_COLOR);
            }
        }
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        for (Module module : AetheriumClient.getInstance().getModuleManager().getEnabledModules()) {
            if (this.isMouseOver(module, Mouse.getX(), Display.getHeight() - Mouse.getY()) && module.isHud() && module.getBounding().getW() > 0) {
                if (button == 0) {
                    int x = (int) ((Mouse.getX()) - module.getBounding().getX());
                    int y = (int) ((Display.getHeight() - Mouse.getY()) - module.getBounding().getY());
                    this.dragging = new Draggable(module, x, y);
                }
                break;
            }
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        dragging = null;
    }

    private boolean isMouseOver(Module module, int mouseX, int mouseY) {
        float minX = module.getBounding().getX();
        float minY = module.getBounding().getY();
        float maxX = minX + module.getBounding().getW();
        float maxY = minY + module.getBounding().getH();
        return mouseX > minX && mouseY > minY && mouseX < maxX && mouseY < maxY;
    }

    private record Draggable(Module module, int x, int y) { }
}
