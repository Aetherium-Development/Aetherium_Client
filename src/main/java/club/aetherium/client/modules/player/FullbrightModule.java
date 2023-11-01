package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;

/**
 * Fullbright Module
 *
 * @author zslddd
 * @date 02-11-2023
 * @project Aetherium_Client
 */


@ModuleMetadata(name = "Fullbright", description = "Makes everything bright")
public class FullbrightModule extends Module {
    private float previousGamma = 0;

    @Subscribe
    public void onEnable() {
        previousGamma = Minecraft.getMinecraft().gameSettings.gammaSetting;
    }

    @Subscribe
    public void onDisable() {
        Minecraft.getMinecraft().gameSettings.gammaSetting = previousGamma;
    }

    @Subscribe
    public void onTick() {
        if (isEnabled()) {
            Minecraft.getMinecraft().gameSettings.gammaSetting = 400.0F;
        }
    }
}
