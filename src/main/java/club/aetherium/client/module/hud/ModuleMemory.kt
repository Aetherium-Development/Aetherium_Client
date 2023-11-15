package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.setting.type.BooleanSetting

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "memory", category = IMetadata.Category.HUD)
class ModuleMemory : AbstractModule() {
    private val displayAsPercentage: BooleanSetting?

    init {
        displayAsPercentage = addSetting(BooleanSetting(true, "display.as.percentage"))
    }

    override val text: String
        get() = if (displayAsPercentage?.value?.equals(true) == true) memoryUsagePercentage else memoryUsageText
    private val memoryUsageText: String
        private get() {
            val totalMemory = Runtime.getRuntime().totalMemory()
            val freeMemory = Runtime.getRuntime().freeMemory()
            val maxMemory = Runtime.getRuntime().maxMemory()
            val usedMemoryMB = ((totalMemory - freeMemory) / (1024 * 1024)).toInt()
            val maxMemoryMB = (maxMemory / (1024 * 1024)).toInt()
            return "Mem: " + usedMemoryMB + "MB / " + maxMemoryMB + "MB"
        }
    private val memoryUsagePercentage: String
        private get() {
            val totalMemory = Runtime.getRuntime().totalMemory()
            val freeMemory = Runtime.getRuntime().freeMemory()
            val usedMemoryPercentage = (totalMemory - freeMemory).toDouble() / totalMemory * 100.0
            return "Mem: " + String.format("%.0f", usedMemoryPercentage) + "%"
        }
}