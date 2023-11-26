package club.aetherium.client.events;

import club.aetherium.api.event.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class Render2D extends Event {
    @Getter @AllArgsConstructor
    public static class Render3D extends Event {
        private float partialTicks;
    }

    public static class Crosshair extends Event {
    }
}