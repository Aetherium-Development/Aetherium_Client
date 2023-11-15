package club.aetherium.api.setting.type;

import club.aetherium.api.setting.Setting;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
public class BooleanSetting extends Setting<Boolean> {

    public BooleanSetting(Boolean value, String name) {
        super(value, name);
    }
}