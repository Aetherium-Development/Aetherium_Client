package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "saturationlevel", category = IMetadata.Category.HUD)
class ModuleSaturationLevel : AbstractModule() {
    override val text: String
        get() = String.format("Saturation: %.0f", mc.thePlayer.foodStats.saturationLevel)
}