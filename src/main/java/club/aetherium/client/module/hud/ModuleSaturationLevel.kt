package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "saturationlevel", category = IMetadata.Category.HUD)
public class ModuleSaturationLevel extends AbstractModule {
    public ModuleSaturationLevel() {
        super();
    }


    @Override
    public String getText() {
        return String.format("Saturation: %.0f", mc.thePlayer.getFoodStats().getSaturationLevel());
    }
}