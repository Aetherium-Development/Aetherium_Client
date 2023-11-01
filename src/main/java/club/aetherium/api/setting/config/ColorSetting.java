package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;

import java.awt.*;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class ColorSetting extends Setting<Color> {
    public ColorSetting(String name, Color value) {
        super(name, value);
    }
}