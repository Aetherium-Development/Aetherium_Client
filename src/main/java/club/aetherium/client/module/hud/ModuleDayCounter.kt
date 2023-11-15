package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "daycounter", category = IMetadata.Category.HUD)
class ModuleDayCounter : AbstractModule() {
    override val text: String
        get() = if (mc.theWorld != null && mc.theWorld.worldInfo != null) {
            val time = mc.theWorld.worldInfo.worldTime / 24000L
            time.toString() + " Day" + if (time != 1L) "s" else ""
        } else {
            "0 Days"
        }
}