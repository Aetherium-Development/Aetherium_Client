package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.FloatSetting;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "Time Changer", description = "Change the time of the world", category = ModuleCategory.PLAYER, hud = false)
public class TimeChangerModule extends Module {
    @Override
    public void init() {
        addSetting(new FloatSetting("Time", 1000.0f, 0.0f, 15000));
    }
}