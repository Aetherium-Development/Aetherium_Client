package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.client.AetheriumClient;

import java.util.ArrayList;
import java.util.List;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Hit Delay Fix", description = "Fixes a bug which delays hits in 1.8.9.", category = ModuleCategory.PLAYER, hud = false)
public class HitDelayFixModule extends Module {

    public static HitDelayFixModule INSTANCE;

    public boolean noHitFix = true;
    private boolean clickTest = false;
    private List<Long> successfulClicks = new ArrayList<>();
    private List<Long> unsuccessfulClicks = new ArrayList<>();

    public HitDelayFixModule() {
        INSTANCE = this;
    }

    @Override
    public void onEnable() {
        AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.WARNING, "Warning", "This mod may be banned on a few servers."));
    }

    public void registerClick(boolean successful) {
        if(clickTest) {
            (successful ? successfulClicks : unsuccessfulClicks).add(System.currentTimeMillis()); //Ternary cuz I'm cool
        }
    }
}