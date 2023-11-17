package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;
import lombok.Getter;
import lombok.Setter;
import ru.hogoshi.Animation;
import ru.hogoshi.AnimationType;
import ru.hogoshi.util.Easings;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class FloatSetting extends Setting<Float> {
    private final float min, max;
    private boolean dragging;

    public FloatSetting(String name, Float value, float min, float max) {
        super(name, value);
        this.min = min;
        this.max = max;
        this.setHeight(35);
        this.animation.setDuration(120);
        this.animation.setEasing(Easings.CUBIC_IN);
        this.animation.setType(AnimationType.EASING);
    }

    public Animation animation = new Animation();
}