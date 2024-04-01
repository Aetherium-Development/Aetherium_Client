package club.aetherium.api.notification;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.math.TimerUtil;
import club.aetherium.api.util.impl.render.animation.Animate;
import club.aetherium.api.util.impl.render.animation.Easing;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import lombok.Getter;
import lombok.Setter;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;
import ru.hogoshi.Animation;
import ru.hogoshi.AnimationType;
import ru.hogoshi.util.Easings;

import java.awt.*;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class Notification extends UIElement {
    private Animate animation2 = new Animate(1f, 430, 0, Easing.EASE_IN_OUT_BACK);

    private final String message, detail;
    private final TimerUtil timer = new TimerUtil();
    private final NotificationType type;

    private boolean done = false;
    private boolean visible = false;
    private boolean created = false;

    public Notification(NotificationType type, String message, String detail) {
        this.message = message;
        this.detail = detail;
        this.type = type;
        setWidth(((int)NanoVGHelper.getInstance().getStringWidth(FontStorage.SEMI_BOLD, 25, message) + 120));
        if((int)NanoVGHelper.getInstance().getStringWidth(FontStorage.SEMI_BOLD, 20, detail) + 140 > getWidth()) {
            setWidth((int)NanoVGHelper.getInstance().getStringWidth(FontStorage.SEMI_BOLD, 20, detail) + 120);
        }
        animation2 = new Animate(1f, 0, getWidth() + 30, Easing.EASE_IN_OUT_CUBIC);
        timer.reset();
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        setHeight(100);
        NanoVGHelper.getInstance().render((vg) -> {
            setX(Display.getWidth() - ((int)animation2.getValue()));
            setY(Display.getHeight() - getHeight() - 30);
            NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());
            NanoVGHelper.getInstance().drawString(FontStorage.LINE_AWESOME, type.getIcon(), (getX() + 15), (getY() + getHeight() / 2), 70, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE , type.getColor());
            NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, getMessage(), (getX() + 100), (getY() + getHeight() / 2) - 17 + 4, 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE , AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, detail, (getX() + 100), (getY() + getHeight() / 2) + 17, 20, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE , AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        });

        if(timer.getElapsedTime() >= 5000) { // why is this very short
            if(!isCreated()) {
                setCreated(true);
                animation2 = new Animate(1f, getWidth() + 30, 0, Easing.EASE_IN_OUT_CUBIC);
            }
            this.visible = true;
        } else {
            this.visible = false;
        }

        if(animation2.isDone() && visible) {
            setDone(true);
        }
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }

}