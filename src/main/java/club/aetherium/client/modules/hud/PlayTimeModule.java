package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.client.AetheriumClient;

import java.util.Date;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Play Time", description = "Shows you the amount of time you've been playing for")
public class PlayTimeModule extends Module {
    @Override
    public String getText() {
        long timePlayed = new Date().getTime() - AetheriumClient.getInstance().getStartTime().getTime();

        long seconds = (timePlayed / 1000) % 60;
        long minutes = (timePlayed / (1000 * 60)) % 60;
        long hours = (timePlayed / (1000 * 60 * 60)) % 24;

        String formattedTime = String.format("%02d:%02d:%02d", hours, minutes, seconds);

        return formattedTime;
    }
}
