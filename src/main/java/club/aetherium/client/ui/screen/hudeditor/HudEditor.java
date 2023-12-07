package club.aetherium.client.ui.screen.hudeditor;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.pos.BoundedRectangle;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;

import java.awt.*;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class HudEditor extends UIScreen {
    private Module dragging = null;
    private BoundedRectangle snapBoundedRectangleHorizontal = new BoundedRectangle(0, 0, 0, 0);
    private BoundedRectangle snapBoundedRectangleVertical = new BoundedRectangle(0, 0, 0, 0);

    private boolean horizontal, vertical;

    /**
     * Renders the screen given the mouse X and Y positions.
     *
     * @param vg
     * @param mouseX The mouse X position.
     * @param mouseY The mouse Y position.
     */
    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        horizontal = false;
        vertical = false;
        snapBoundedRectangleHorizontal = new BoundedRectangle(0, 0, 0, 0);
        snapBoundedRectangleVertical = new BoundedRectangle(0, 0, 0, 0);

        if(dragging != null) {
            dragging.getBoundedRectangle().setX(mouseX - dragging.getOffsetX());
            dragging.getBoundedRectangle().setY(mouseY - dragging.getOffsetY());
        }

        for (Module module : AetheriumClient.getInstance().getModuleManager().getEnabledModules()) {
            if(module.isHud()) {
                if(PositionUtil.isRectHovered(module.getBoundedRectangle().getX(), module.getBoundedRectangle().getY(), module.getBoundedRectangle().getW(), module.getBoundedRectangle().getH(), mouseX, mouseY)) {
                    NanoVGHelper.getInstance().drawRect(module.getBoundedRectangle().getX(), module.getBoundedRectangle().getY(), module.getBoundedRectangle().getW(), module.getBoundedRectangle().getH(), new Color(0, 0, 0, 120));
                    NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, module.getName(), module.getBoundedRectangle().getX(), module.getBoundedRectangle().getY() - 25f, 20f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, Color.WHITE);
                }
            }

            if(dragging != null && dragging != module) {
                if(module.isHud()) {
                    snap(module);
                }
            }
        }
    }

    public void snap(Module m) {
        if(PositionUtil.isWithinBounds(dragging.getBoundedRectangle().getX(), m.getBoundedRectangle().getX(), 7)) {
            dragging.getBoundedRectangle().setX(m.getBoundedRectangle().getX());
            snapBoundedRectangleHorizontal.setX(dragging.getBoundedRectangle().getX());
            horizontal = true;
        }

        if(PositionUtil.isWithinBounds(dragging.getBoundedRectangle().getY(), m.getBoundedRectangle().getY(), 7)) {
            dragging.getBoundedRectangle().setY(m.getBoundedRectangle().getY());
            snapBoundedRectangleVertical.setY(dragging.getBoundedRectangle().getY());
            vertical = true;
        }

//        if(PositionUtil.isWithinBounds(dragging.getBounding().getX() + dragging.getBounding().getW(), m.getBounding().getX() + m.getBounding().getW(), 7)) {
//            dragging.getBounding().setX(m.getBounding().getX() - m.getBounding().getW());
//            snapBoundingHorizontal.setX(dragging.getBounding().getW() + m.getBounding().getW());
//            horizontal = true;
//        }
//
//        if(PositionUtil.isWithinBounds(dragging.getBounding().getY() + dragging.getBounding().getH(), m.getBounding().getY() + m.getBounding().getH(), 7)) {
//            dragging.getBounding().setY(m.getBounding().getY() - m.getBounding().getH());
//            snapBoundingVertical.setY(dragging.getBounding().getH() + m.getBounding().getH());
//            vertical = true;
//        }

        if(horizontal) {
            NanoVGHelper.getInstance().drawRect(snapBoundedRectangleHorizontal.getX(), 0, 2, Display.getHeight(), Color.BLACK);
        }

        if(vertical) {
            NanoVGHelper.getInstance().drawRect(0, snapBoundedRectangleVertical.getY(), Display.getWidth(), 2, Color.BLACK);
        }
    }

    /**
     * Fired when the mouse is pressed.
     *
     * @param mouseX The mouse X position.
     * @param mouseY The mouse Y position.
     * @param button The mouse button pressed. (Left or right)
     */
    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        if (dragging == null) {
            for (Module module : AetheriumClient.getInstance().getModuleManager().getEnabledModules()) {
                if (PositionUtil.isRectHovered(module.getBoundedRectangle().getX(), module.getBoundedRectangle().getY(), module.getBoundedRectangle().getW(), module.getBoundedRectangle().getH(), mouseX, mouseY)) {
                    dragging = module;
                    dragging.setOffsetX(mouseX - dragging.getBoundedRectangle().getX());
                    dragging.setOffsetY(mouseY - dragging.getBoundedRectangle().getY());
                }
            }
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode)  {
        if(keyCode == Keyboard.KEY_ESCAPE) {
            Minecraft.getMinecraft().displayGuiScreen(AetheriumClient.getInstance().getClickGUI());
        }
    }

    /**
     * Fired when the mouse is released.
     *
     * @param mouseX The mouse X position.
     * @param mouseY The mouse Y position.
     */
    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        dragging = null;
    }
}