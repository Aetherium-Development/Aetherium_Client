package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.api.setting.type.BooleanSetting;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "memory", category = IMetadata.Category.HUD)
public class ModuleMemory extends AbstractModule {
    private final BooleanSetting displayAsPercentage;

    public ModuleMemory() {
        super();
        displayAsPercentage = addSetting(new BooleanSetting(true, "display.as.percentage"));
    }

    @Override
    public String getText() {
        return displayAsPercentage.getValue() ? getMemoryUsagePercentage() : getMemoryUsageText();
    }

    private String getMemoryUsageText() {
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        long maxMemory = Runtime.getRuntime().maxMemory();
        int usedMemoryMB = (int) ((totalMemory - freeMemory) / (1024 * 1024));
        int maxMemoryMB = (int) (maxMemory / (1024 * 1024));

        return "Mem: " + usedMemoryMB + "MB / " + maxMemoryMB + "MB";
    }

    private String getMemoryUsagePercentage() {
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        double usedMemoryPercentage = ((double) (totalMemory - freeMemory) / totalMemory) * 100.0;

        return "Mem: " + String.format("%.0f", usedMemoryPercentage) + "%";
    }
}