package club.aetherium.api.event;

import lombok.Getter;
import net.minecraft.entity.Entity;
import net.minecraft.util.IChatComponent;

/**
 * @author refactoring
 * @date 11-10-2023
 */
public class PlayerEvent {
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

    @Getter
    public static class HeadRotation {
        private final float yaw;
        private final float pitch;

        public HeadRotation(float yaw, float pitch) {
            this.yaw = yaw;
            this.pitch = pitch;
        }
    }
}