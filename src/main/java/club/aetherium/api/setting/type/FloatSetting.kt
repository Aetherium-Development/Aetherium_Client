package club.aetherium.api.setting.type;

import club.aetherium.api.setting.Setting;
import lombok.Getter;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
public class FloatSetting extends Setting<Float> {
    @Getter
    public final float min,max;

    public FloatSetting(float value, float min, float max, String key) {
        super(value, key);
        this.min = min;
        this.max = max;
    }
}