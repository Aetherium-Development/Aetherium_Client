package club.aetherium.api.setting.aether;

import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.*;
import com.google.common.collect.Sets;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Set;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class AetherSettings {
    private final HashMap<String, Setting<?>> settings;


    public AetherSettings() {
        this.settings = new HashMap<>();
    }


    public void addSetting(Setting<?> setting) {
        this.settings.put(setting.getName(), setting);
    }

    public BooleanSetting getBooleanSetting(String name) {
        return (BooleanSetting) this.settings.values().stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public IntegerSetting getIntegerSetting(String name) {
        return (IntegerSetting) this.settings.values().stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public FloatSetting getFloatSetting(String name) {
        return (FloatSetting) this.settings.values().stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public ColorSetting getColorSetting(String name) {
        return (ColorSetting) this.settings.values().stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public ModeSetting getModeSetting(String name) {
        return (ModeSetting) this.settings.values().stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}