package club.aetherium.client.ui.screen.modmenu.category;

import club.aetherium.api.util.impl.render.animation.SimpleAnimation;

/**
 * @author refactoring
 * @date 10-11-2023
 * @project aether
 */
public enum CategoryEnum {
    HOME,
    MODULES,
    SETTINGS;

    public SimpleAnimation animation = new SimpleAnimation(0);
}
