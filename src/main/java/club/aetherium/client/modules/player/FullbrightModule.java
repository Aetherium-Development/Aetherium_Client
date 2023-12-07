package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;

/**
 * @author refactoring
 * @date 05-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "Fullbright", description = "Makes everything bright", category = ModuleCategory.PLAYER, hud = false)
public class FullbrightModule extends Module {
    private float previousGamma = 0; // previous gamma that was used before changing

    @Override
    public void onEnable() {
        previousGamma = mc.gameSettings.gammaSetting;
        mc.gameSettings.gammaSetting = 100;
    }

    @Override
    public void onDisable() {
        mc.gameSettings.gammaSetting = previousGamma;
    }
}