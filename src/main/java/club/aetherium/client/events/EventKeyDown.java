package club.aetherium.client.events;

import club.aetherium.api.event.Event;
import lombok.Getter;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter
public class EventKeyDown extends Event {
    private final int keyCode;

    public EventKeyDown(int keyCode) {
        this.keyCode = keyCode;
    }
}