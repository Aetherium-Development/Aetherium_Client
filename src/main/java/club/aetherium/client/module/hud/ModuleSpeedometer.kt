package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.utils.PlayerUtil.Companion.speed

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "speedometer", category = IMetadata.Category.HUD)
class ModuleSpeedometer : AbstractModule() {
    override val text: String
        get() = String.format("%.1f", speed) + " m/s"
}