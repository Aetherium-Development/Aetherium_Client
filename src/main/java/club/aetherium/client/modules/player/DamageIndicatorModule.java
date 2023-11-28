package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.client.AetheriumClient;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Damage Indicator", description = "Renders a health bar on top of Players", category = MetaCategory.PLAYER, hud = false)
public class DamageIndicatorModule extends Module {
    @Override
    public void onEnable() {
        AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.WARNING, "Warning", "This mod may be banned on some servers."));
    }
}