package club.aetherium.client.module.multiplayer

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.client.event.EventTick
import io.github.nevalackin.radbus.Listen
import java.util.*

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "autotip", category = IMetadata.Category.MULTIPLAYER)
class ModuleAutoTip : AbstractModule() {
    private var lastTime: Long = 0
    @Listen
    fun onTick(e: EventTick?) {
        try {
            val flag: Boolean
            flag = if (mc.currentServerData == null) {
                false
            } else {
                val serverIp = mc.currentServerData.serverIP
                serverIp.lowercase(Locale.getDefault())
                    .endsWith("hypixel.net") || serverIp.lowercase(Locale.getDefault()).endsWith("hypixel.io")
            }
            if (System.currentTimeMillis() - lastTime > 200000 && flag) { // every 20 minutes
                if (mc.thePlayer != null) {
                    mc.thePlayer.sendChatMessage("/tip all")
                    lastTime = System.currentTimeMillis()
                }
            }
        } catch (ignored: Exception) {
        }
    }
}