package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;

/**
 * @author refactoring
 * @date 02-11-2023
 * @project Aetherium_Client
 */
public class SeperatorSetting extends Setting<String> {

    public SeperatorSetting(String name) {
        super(name, name);
    }
}