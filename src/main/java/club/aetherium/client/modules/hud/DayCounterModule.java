package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;

/**
 * Day Counter Module
 *
 * @author zslddd
 * @date 02-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Day Counter", description = "Shows the amount of days that have passed in a world")

public class DayCounterModule extends Module {
    @Override
    public String getText() {
        return getDayCountText();
    }

    private String getDayCountText() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.theWorld != null && mc.theWorld.getWorldInfo() != null) {
            long time = mc.theWorld.getWorldInfo().getWorldTime() / 24000L;
            return time + " Day" + (time != 1L ? "s" : "");
        } else {
            return "0 Days";
        }
    }
}
