package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;

/**
 * @author refactoring
 */
public class CellSetting extends Setting<boolean[][]> {
    public CellSetting(String name, boolean[][] value) {
        super(name, value);
        setHeight(50);
    }
}
