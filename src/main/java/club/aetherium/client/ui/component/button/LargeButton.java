package club.aetherium.client.ui.component.button;

import club.aetherium.client.ui.UIElement;
import lombok.AllArgsConstructor;

import java.awt.*;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@AllArgsConstructor
public class LargeButton extends UIElement {

    private final String text;

    @Override
    public void renderElement(float mouseX, float mouseY) {
//        NanoVGHelper.getInstance().drawRect(this.x, this.y, this.x + this.width, this.y + this.height, new Color(0,0,0, 100));        //Cba to do this.
        this.mc.fontRendererObj.drawString(this.text, this.x + this.width / 2 - (this.mc.fontRendererObj.getStringWidth(this.text) / 2) , this.y + 4, -1);
        if(this.mouseInside(mouseX, mouseY)) {
            this.mc.fontRendererObj.drawString(this.text, this.x + this.width / 2 - (this.mc.fontRendererObj.getStringWidth(this.text) / 2) , this.y + 4, Color.BLUE.getRGB());
        }
    }

    @Override public void mouseClicked(float mouseX, float mouseY, int button) {}

    @Override public void mouseReleased(float mouseX, float mouseY) {}
}
