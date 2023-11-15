package club.aetherium.api.setting.type;

import club.aetherium.api.setting.Setting;

import java.awt.*;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
public class ColorSetting extends Setting<Color> {

    public ColorSetting(Color value, String key) {
        super(value, key);
    }
}