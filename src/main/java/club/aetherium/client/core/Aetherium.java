package club.aetherium.client.core;

import club.aetherium.api.event.EventManager;
import lombok.Getter;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter
public class Aetherium {
    @Getter private static Aetherium instance;

    public Aetherium() {
        Aetherium.instance = this;
    }

    public void init() {

    }

    public void postInit() {

    }
}