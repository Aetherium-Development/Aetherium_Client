package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;

/**
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "Saturation", description = "Display your saturation level", hud = true)
public class SaturationLevelModule extends Module {
    @Override
    public String getText() {
        return String.format("Saturation: %.0f", Minecraft.getMinecraft().thePlayer.getFoodStats().getSaturationLevel());
    }
}
