package club.aetherium.api.event;

import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public abstract class Event {
    private boolean canceled = false;
}