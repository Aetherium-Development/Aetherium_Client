package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.ColorSetting;

import java.awt.*;

/**
 * Hit Color Changer Module
 *
 * @author thepython
 * @date 05-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "Hit Color", description = "Change the color of the hit animation", category = ModuleCategory.PLAYER, hud = false)
public class HitColorModule extends Module {

    private ColorSetting hitColor;

    @Override
    public void init() {
        hitColor = new ColorSetting("Color", Color.RED);
        addSetting(hitColor);
        super.init();
    }
}
