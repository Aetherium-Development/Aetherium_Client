package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;
import lombok.Getter;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter
public class FloatSetting extends Setting<Float> {
    private final float min, max;
    public FloatSetting(String name, Float value, float min, float max) {
        super(name, value);
        this.min = min;
        this.max = max;
    }
}