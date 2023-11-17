package club.aetherium.api.notification;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.math.TimerUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import lombok.Getter;
import me.surge.animation.Animation;
import me.surge.animation.Easing;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;

import java.awt.*;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Getter
public class Notification extends UIElement {
    private final SimpleAnimation animation = new SimpleAnimation(0);
    private final String message, detail;
    private final TimerUtil timer = new TimerUtil();
    private boolean done = false;

    public boolean isShown() {
        return !this.isDone();
    }

    public Notification(NotificationType type, String message, String detail) {
        this.message = message;
        this.detail = detail;
        setWidth(400);
        setHeight(50);
        timer.reset();
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().render((vg) -> {
            setX(Display.getWidth() - ((int)animation.getValue()));
            setY(Display.getHeight() - getHeight() - 30);
            NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());
            NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, getMessage(), getX() + getWidth() / 2, getY() + getHeight() / 2, 25, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE , AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        });

        animation.setAnimation(430, 20);

        if(timer.getElapsedTime() >= 2500) {
            this.done = true;
        } else {
            this.done = false;
        }
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }

}