package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.client.events.Tick;
import com.google.common.eventbus.Subscribe;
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
    private boolean displayAsPercentage = true;

    @Override
    public void init() {
        addSetting(new BooleanSetting("Display as Percentage", true));
    }

    @Override
    public String getText() {
        return displayAsPercentage ? getMemoryUsagePercentage() : getMemoryUsageText();
    }

    private String getMemoryUsageText() {
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        long maxMemory = Runtime.getRuntime().maxMemory();
        int usedMemoryMB = (int) ((totalMemory - freeMemory) / (1024 * 1024));
        int maxMemoryMB = (int) (maxMemory / (1024 * 1024));

        return "Memory: " + usedMemoryMB + "MB / " + maxMemoryMB + "MB";
    }

    private String getMemoryUsagePercentage() {
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        double usedMemoryPercentage = ((double) (totalMemory - freeMemory) / totalMemory) * 100.0;

        return "Memory Usage: " + String.format("%.2f", usedMemoryPercentage) + "%";
    }

    @Subscribe
    public void onTick(Tick tick) {
        displayAsPercentage = getBooleanSetting("Display as Percentage").getValue();
    }
}
