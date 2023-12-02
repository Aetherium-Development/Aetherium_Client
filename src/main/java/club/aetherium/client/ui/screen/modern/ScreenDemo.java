package club.aetherium.client.ui.screen.modern;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.modern.impl.Container;
import club.aetherium.client.ui.framework.modern.impl.dom.Div;
import club.aetherium.client.ui.framework.modern.impl.dom.impl.WindowContainer;
import club.aetherium.client.ui.framework.modern.layout.impl.FlowLayout;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 */
public class ScreenDemo extends UIScreen {
    private WindowContainer win = new WindowContainer(new FlowLayout(20f), 1200, 650);

    @Override
    public void initGui() {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);

        win.getChildren().clear();
        win.addChild(new DropdownList(win.getX() + 50, win.getY() + 50, 200, 50));
        win.addChild(new DropdownList(win.getX() + 50, win.getY() + 50, 200, 50));
    }

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGWrapper.startFrame();
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);
        win.setLayout(new FlowLayout(20f));
        win.render();
        NanoVGWrapper.endFrame();
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        win.click();
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        win.handleInput();
    }
}
