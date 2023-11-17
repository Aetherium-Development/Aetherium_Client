package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;

import java.util.ArrayList;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
public class ModeSetting extends Setting<String> {
    private final ArrayList<String> values;

    public ModeSetting(String name, String value, ArrayList<String> values) {
        super(name, value);
        this.values = values;
        setHeight(35);
    }

    public String getNextMode() {
        int currentIndex = values.indexOf(getValue());
        int nextIndex = (currentIndex + 1) % values.size();
        return values.get(nextIndex);
    }
}