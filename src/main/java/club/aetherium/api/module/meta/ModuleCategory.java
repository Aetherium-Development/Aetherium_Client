package club.aetherium.api.module.meta;

import lombok.Getter;

/**
 * Category of a module
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter
public enum ModuleCategory {
    ALL("All"),
    GENERAL("General"),
    HUD("HUD"),
    MULTIPLAYER("Multiplayer"),
    PLAYER("Player");

    ModuleCategory(String category) {
        this.string = category;
    }

    private final String string;
}
