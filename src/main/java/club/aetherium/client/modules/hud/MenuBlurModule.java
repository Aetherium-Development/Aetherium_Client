package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Menu Blur", description = "Renders a blur behind menus", hud = false)
public class MenuBlurModule extends Module {
    public MenuBlurModule() {
//        this.addSetting(new BooleanSetting("Intensity", true));
    }
}