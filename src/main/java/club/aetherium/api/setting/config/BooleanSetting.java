package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;
import club.aetherium.api.util.impl.render.animation.Animate;
import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(String name, Boolean value) {
        super(name, value);
        setHeight(35);
    }

    private Animate animate;
    private boolean one, two;
}