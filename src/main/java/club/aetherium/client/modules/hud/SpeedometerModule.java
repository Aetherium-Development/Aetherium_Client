package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.util.impl.mc.PlayerUtil;

import java.math.BigDecimal;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project Aetherium Client
 */
@ModuleMetadata(name = "Speedometer", description = "Shows your speed in meters per second.")
public class SpeedometerModule extends Module {
    @Override
    public String getText() {
        return String.format("%.1f", PlayerUtil.getSpeed()) + " m/s";
    }
}