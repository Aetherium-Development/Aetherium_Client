package club.aetherium.client.ui.screen;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;

import java.awt.*;

/** this is not going to be used
 * god save me
 * - zslddd
 */

public class LoginUI extends UIScreen{

    private final BasicButton microsoft = new BasicButton("Microsoft");
    private final BasicButton cracked = new BasicButton("Cracked");
    private final BasicButton cancel = new BasicButton("Close");

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);
        this.microsoft.renderElement(mouseX, mouseY);
        this.cracked.renderElement(mouseX, mouseY);
        this.cancel.renderElement(mouseX, mouseY);
    }

    @Override
    public void initGui() {
        this.microsoft.setX(Display.getWidth() / 2 - 150).setY(Display.getHeight() / 2).setWidth(300).setHeight(50);
        this.cracked.setX(Display.getWidth() / 2 - 150).setY(Display.getHeight() / 2).setWidth(300).setHeight(50);
        this.cancel.setX(Display.getWidth() / 2 - 150).setY(Display.getHeight() / 2).setWidth(300).setHeight(50);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        if (this.cancel.mouseInside(mouseX, mouseY)) {
            this.mc.displayGuiScreen(new MainMenu());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }

}
