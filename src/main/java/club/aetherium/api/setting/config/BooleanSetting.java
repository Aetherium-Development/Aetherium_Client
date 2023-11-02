package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(String name, Boolean value) {
        super(name, value);
        setHeight(50);
    }
}