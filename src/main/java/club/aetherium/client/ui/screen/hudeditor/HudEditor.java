package club.aetherium.client.ui.screen.hudeditor;

import club.aetherium.api.module.Module;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.api.util.impl.render.TextRenderer;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;

import java.awt.*;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class HudEditor extends UIScreen {
    private Module dragging = null;

    /**
     * Renders the screen given the mouse X and Y positions.
     *
     * @param vg
     * @param mouseX The mouse X position.
     * @param mouseY The mouse Y position.
     */
    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        if(dragging != null) {
            dragging.getBounding().setX(mouseX - dragging.getOffsetX());
            dragging.getBounding().setY(mouseY - dragging.getOffsetY());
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
                if (PositionUtil.isRectHovered(module.getBounding().getX(), module.getBounding().getY(), module.getBounding().getW(), module.getBounding().getH(), mouseX, mouseY)) {
                    dragging = module;
                    dragging.setOffsetX(mouseX - dragging.getBounding().getX());
                    dragging.setOffsetY(mouseY - dragging.getBounding().getY());
                }
            }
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