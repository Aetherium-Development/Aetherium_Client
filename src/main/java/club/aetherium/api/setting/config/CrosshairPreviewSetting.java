package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;

/**
 * @author refactoring
 * @date 02-11-2023
 * @project Aetherium_Client
 */
public class CrosshairPreviewSetting extends Setting<String> {

    public CrosshairPreviewSetting(String name) {
        super(name, name);
    }
}