package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;
import lombok.Getter;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter
public class IntegerSetting extends Setting<Integer> {
    private final int min, max;
    public IntegerSetting(String name, Integer value, int min, int max) {
        super(name, value);
        this.min = min;
        this.max = max;
    }
}