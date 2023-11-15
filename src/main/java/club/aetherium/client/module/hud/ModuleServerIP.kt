package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "serverip", category = IMetadata.Category.HUD)
class ModuleServerIP : AbstractModule() {
    override val text: String
        get() = serverIP
    private val serverIP: String
        private get() {
            val serverData = mc.currentServerData
            return if (serverData != null) {
                serverData.serverIP
            } else {
                "Singleplayer"
            }
        }
}