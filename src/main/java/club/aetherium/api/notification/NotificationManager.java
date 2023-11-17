package club.aetherium.api.notification;

import club.aetherium.api.util.impl.io.Logger;

import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
public class NotificationManager {
    private final LinkedBlockingQueue<Notification> notifications = new LinkedBlockingQueue<>();
    private Notification rendering;

    public void create(Notification notification) {
        notifications.add(notification);
    }

    public void hook$render() {
        if (rendering != null && rendering.isDone()) {
            rendering = null;
        }

        if (rendering == null && !notifications.isEmpty()) {
            rendering = notifications.poll();
        }

        if(rendering != null) {
            Logger.info(rendering.getMessage());
            rendering.renderElement(0, 0);
        }
    }
}