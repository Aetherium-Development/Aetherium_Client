package club.aetherium.client.ui.framework.element;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.platform.Platform;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.animation.Animate;
import club.aetherium.api.util.impl.render.animation.Easing;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import lombok.AllArgsConstructor;
import lombok.Setter;
import me.surge.animation.ColourAnimation;
import org.lwjgl.nanovg.NanoVG;
import ru.hogoshi.Animation;
import ru.hogoshi.AnimationType;
import ru.hogoshi.util.Easings;

import java.awt.*;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Setter
public class BasicButton extends UIElement {
    private String text;

    private boolean has, has2;

    private final SimpleAnimation simpleAnimation = new SimpleAnimation(0);
    private Animate animation = new Animate(0.2f, 50, 0, Easing.EASE_IN_OUT_CUBIC);

    public BasicButton(String text) {
        this.text = text;
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(this.x, this.y, this.width, this.height, 10,
                ColorUtil.transition(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary(),
                        ColorUtil.transition(new Color(120, 120, 120), AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary(), 0.2f), simpleAnimation.getValue()));
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, this.text, this.x + this.width / 2, this.y + this.height / 2, 27, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, this.text, this.x + this.width / 2, this.y + this.height / 2, 27, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, new Color(166, 244, 250, (int) simpleAnimation.getValue()));

        if(mouseInside(mouseX, mouseY)) {
            simpleAnimation.setAnimation(0,18);
        } else {
            simpleAnimation.setAnimation(1,18);
        }
    }

    @Override public void mouseClicked(float mouseX, float mouseY, int button) {}

    @Override public void mouseReleased(float mouseX, float mouseY) {}
}
