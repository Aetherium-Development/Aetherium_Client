package club.aetherium.client.events;

import club.aetherium.api.event.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.entity.Entity;
import net.minecraft.util.IChatComponent;

/**
 * @author refactoring
 * @date 11-10-2023
 */
public class EventPlayer {
    @Getter
    public static class Attack {
        private final Entity target;
        public Attack(Entity target) {
            this.target = target;
        }
    }

    @Getter
    public static class Damage {
        private final Entity target;
        public Damage(Entity target) {
            this.target = target;
        }
    }

    @Getter
    public static class Chat extends Event {
        private final IChatComponent message;
        public Chat(IChatComponent message) {
            this.message = message;
        }
    }

    @Getter @Setter
    @AllArgsConstructor
    public static class FOVChange {
        private float fov;
    }
}