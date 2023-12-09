package club.aetherium.client.ui.framework.element;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.cursor.SystemCursors;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import lombok.Setter;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Setter
public class BasicIconButton extends UIElement {
    private String text;

    private boolean has, has2;

    private final SimpleAnimation simpleAnimation = new SimpleAnimation(0);

    public BasicIconButton(String text) {
        this.text = text;
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(this.x, this.y, this.width, this.height, 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary());
        NanoVGHelper.getInstance().drawString(FontStorage.LINE_AWESOME, this.text, this.x + this.width / 2, this.y + this.height / 2, 27, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().drawRoundedRect(this.x, this.y, this.width, this.height, 10, new Color(255, 255, 255, (int)simpleAnimation.getValue()));

        if(mouseInside(mouseX, mouseY)) {
            SystemCursors.setCursor(SystemCursors.POINTING_HAND);
            simpleAnimation.setAnimation(50, 16);
        } else {
            SystemCursors.setCursor(SystemCursors.ALL_CURSOR);
            simpleAnimation.setAnimation(0, 16);
        }
    }

    @Override public void mouseClicked(float mouseX, float mouseY, int button) {}

    @Override public void mouseReleased(float mouseX, float mouseY) {}
}
