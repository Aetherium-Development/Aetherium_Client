package club.aetherium.api.event;

import club.aetherium.api.event.bus.PubSub;
import lombok.Getter;

public class EventManager {
    @Getter
    private static final PubSub<Event> pubSub = PubSub.newInstance(System.err::println);
}