package club.aetherium.api.setting;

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

    public Setting(String name, T value) {
        this.name = name;
        this.value = value;
        this.defaultValue = value;
    }
}