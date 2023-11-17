package club.aetherium.api.notification;

import club.aetherium.api.util.impl.font.IconHelper;
import lombok.Getter;

import java.awt.*;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Getter
public enum NotificationType {
    INFO(IconHelper.info_circle, new Color(97, 185, 189, 255)),
    WARNING(IconHelper.exclamation_circle, new Color(247, 255, 116, 255)),
    ERROR(IconHelper.exclamation_circle, new Color(255, 157, 157, 255));
    
    NotificationType(String icon, Color col) {
        this.icon = icon;
        this.color = col;
    }
    
    private final String icon;
    private final Color color;
}
