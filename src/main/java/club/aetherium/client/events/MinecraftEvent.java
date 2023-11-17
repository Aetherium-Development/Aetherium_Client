package club.aetherium.client.events;

import club.aetherium.api.event.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project aether
 */
public class MinecraftEvent {
    public static class SwitchTexture extends Event { }

    @Getter @Setter @AllArgsConstructor
    public static class Scroll extends Event {
        private float amount;
    }
}