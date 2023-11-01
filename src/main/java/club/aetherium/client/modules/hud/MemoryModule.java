package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;

/**
 * Memory Module
 *
 * @author zslddd
 * @date 01-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Memory", description = "Shows memory usage on the screen")
public class MemoryModule extends Module {
    private Minecraft mc = Minecraft.getMinecraft();

    @Override
    public String getText() {
        return getMemoryUsageText();
    }

    private String getMemoryUsageText() {
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        long maxMemory = Runtime.getRuntime().maxMemory();
        int usedMemoryMB = (int) ((totalMemory - freeMemory) / (1024 * 1024));
        int maxMemoryMB = (int) (maxMemory / (1024 * 1024));

        return "Memory: " + usedMemoryMB + "MB / " + maxMemoryMB + "MB";
    }
}