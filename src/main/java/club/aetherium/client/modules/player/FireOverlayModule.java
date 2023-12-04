package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.FloatSetting;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Fire Overlay", description = "Customize the fire overlay.", category = MetaCategory.PLAYER, hud = false)
public class FireOverlayModule extends Module {
    public FloatSetting fireOverlayHeight;
    public FloatSetting fireOverlayOpacity;
    public BooleanSetting hideOverlay;

    @Override
    public void init() {
        fireOverlayHeight = new FloatSetting("Fire Overlay Height", 2.5f, -0.5f, 1.5f);
        fireOverlayOpacity = new FloatSetting("Fire Overlay Opacity", 1.0f, 0, 1.0f);
        hideOverlay = new BooleanSetting("Hide overlay when you have fire resistance", false);
    }
}
