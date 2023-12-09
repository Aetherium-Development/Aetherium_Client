package club.aetherium.client.events;

import club.aetherium.api.event.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.scoreboard.ScoreObjective;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class EventRenderHud extends Event {
    @Getter @AllArgsConstructor
    public static class Render3D extends Event {
        private float partialTicks;
    }

    public static class Crosshair extends Event {
    }

    public static class Bossbar extends Event {
    }

    public static class Shadow extends Event {
    }

    @Getter @AllArgsConstructor
    public static class ScoreBoard extends Event {
        private final ScoreObjective objective;
    }
}