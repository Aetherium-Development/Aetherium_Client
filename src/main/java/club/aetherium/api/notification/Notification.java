package club.aetherium.api.notification;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.util.impl.math.TimerUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.ui.framework.UIElement;

import java.awt.*;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
public class Notification extends UIElement {
    private final SimpleAnimation animation = new SimpleAnimation(0);

    private final String message, detail;
    private final TimerUtil timer = new TimerUtil();

    public Notification(NotificationType type, String message, String detail) {
        this.message = message;
        this.detail = detail;
        setWidth(250);
        setHeight(100);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().render((vg) -> {
            NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10, Color.WHITE);
        });
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}