package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import java.text.SimpleDateFormat
import java.util.*

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "clock", category = IMetadata.Category.HUD)
class ModuleClock : AbstractModule() {
    override val text: String
        get() {
            val sdf = SimpleDateFormat("HH:mm")
            val currentTime = Date()
            return sdf.format(currentTime)
        }
}