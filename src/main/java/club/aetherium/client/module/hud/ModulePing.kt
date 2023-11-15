package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "ping", category = IMetadata.Category.HUD)
class ModulePing : AbstractModule() {
    override val text: String
        get() = (if (mc.getNetHandler() != null && mc.getNetHandler()
                .getPlayerInfo(mc.thePlayer.uniqueID) != null
        ) mc.getNetHandler().getPlayerInfo(
            mc.thePlayer.uniqueID
        ).responseTime.toString() else -1).toString() + " ms"
}