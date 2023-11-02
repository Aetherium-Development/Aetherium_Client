package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;

/**
 * @author zslddd
 * @date 01-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Coordinates", description = "Display coordinates on the screen")

public class XYZMod extends Module{
    @Override
    public String getText() {
        return getXYZString();
    }

    private String getXYZString() {
        return String.format("X: %.0f Y: %.0f Z: %.0f", mc.getRenderViewEntity().posX, mc.getRenderViewEntity().posY, mc.getRenderViewEntity().posZ);
    }
}
