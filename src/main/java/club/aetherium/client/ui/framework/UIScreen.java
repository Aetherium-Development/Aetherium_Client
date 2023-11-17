package club.aetherium.client.ui.framework;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.platform.Platform;
import net.minecraft.client.gui.GuiScreen;

/**
 * "Custom" screen for future UIs to extend off of.
 * Makes it easier when building bridge.
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public abstract class UIScreen extends GuiScreen {

    /**
     * Renders the screen given the mouse X and Y positions.
     *
     * @param mouseX The mouse X position.
     * @param mouseY The mouse Y position.
     */
    public abstract void renderUI(long vg, float mouseX, float mouseY);

    /**
     * Fired when the mouse is pressed.
     *
     * @param mouseX The mouse X position.
     * @param mouseY The mouse Y position.
     * @param button The mouse button pressed. (Left or right)
     */
    public abstract void mousePressed(float mouseX, float mouseY, int button);

    /**
     * Fired when the mouse is released.
     *
     * @param mouseX The mouse X position.
     * @param mouseY The mouse Y position.
     */
    public abstract void mouseReleased(float mouseX, float mouseY);

    // call abstract methods
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
        NanoVGHelper.getInstance().render((vg) -> this.renderUI(vg, Platform.getMouse().getX(), Platform.getMouse().getY()));
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        this.mousePressed(Platform.getMouse().getX(), Platform.getMouse().getY(), mouseButton);
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        this.mouseReleased(Platform.getMouse().getX(), Platform.getMouse().getY());
    }
}
