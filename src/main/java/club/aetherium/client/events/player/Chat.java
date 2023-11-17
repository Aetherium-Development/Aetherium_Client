package club.aetherium.client.events.player;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.util.IChatComponent;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@AllArgsConstructor @Getter
public class Chat {
    private IChatComponent component;
}