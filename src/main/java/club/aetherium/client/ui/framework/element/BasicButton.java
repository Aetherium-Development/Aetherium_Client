package club.aetherium.client.ui.framework.element;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.platform.Platform;
import club.aetherium.api.util.impl.cursor.SystemCursors;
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
    private Animate animation1 = new Animate(0.2f, 0, 0);
    public BasicButton(String text) {
        this.text = text;
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(this.x, this.y, this.width, this.height, 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary());
        if(has && !animation1.isDone() || has2) {
            NanoVGHelper.getInstance().drawRoundedRect(this.x, this.y, (float)animation1.getValue(), this.height, 10,
                    ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), 120));
        }
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, this.text, this.x + this.width / 2, this.y + this.height / 2, 27, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        if(mouseInside(mouseX, mouseY)) {
            SystemCursors.setCursor(SystemCursors.POINTING_HAND);

            has = false;
            if(!has2) {
                has2 = true;
                animation1 = new Animate(0.3f, 0, getWidth(), Easing.EASE_IN_QUAD);
            }
        } else {
            SystemCursors.setCursor(SystemCursors.ALL_CURSOR);

            has2 = false;
            if(!has) {
                has = true;
                animation1 = new Animate(0.3f, getWidth(), 0, Easing.EASE_OUT_QUAD);
            }
        }
    }

    @Override public void mouseClicked(float mouseX, float mouseY, int button) {}

    @Override public void mouseReleased(float mouseX, float mouseY) {}
}
