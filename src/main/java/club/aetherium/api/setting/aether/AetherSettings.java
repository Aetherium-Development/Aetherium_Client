package club.aetherium.api.setting.aether;

import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.setting.config.IntegerSetting;
import com.google.common.collect.Sets;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class AetherSettings {
    private final Set<Setting<?>> settings;


    public AetherSettings() {
        this.settings = Sets.newLinkedHashSet();
    }


    public void addSetting(Setting<?> setting) {
        this.settings.add(setting);
    }

    public BooleanSetting getBooleanSetting(String name) {
        return (BooleanSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public IntegerSetting getIntegerSetting(String name) {
        return (IntegerSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public FloatSetting getFloatSetting(String name) {
        return (FloatSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public ColorSetting getColorSetting(String name) {
        return (ColorSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}