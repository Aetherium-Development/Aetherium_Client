package club.aetherium.api.setting;

import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public abstract class Setting<T> {
    private T value;
    private T defaultValue;
    private String name;
    private float height;

    public Setting(String name, T value) {
        this.name = name;
        this.value = value;
        this.defaultValue = value;
    }

    // animations
    private SimpleAnimation animation1 = new SimpleAnimation(0);
}