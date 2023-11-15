package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.utils.PlayerUtil;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "speedometer", category = IMetadata.Category.HUD)
public class ModuleSpeedometer extends AbstractModule {

    public ModuleSpeedometer() {
        super();
    }

    @Override
    public String getText() {
        return String.format("%.1f", PlayerUtil.Companion.getSpeed()) + " m/s";
    }
}