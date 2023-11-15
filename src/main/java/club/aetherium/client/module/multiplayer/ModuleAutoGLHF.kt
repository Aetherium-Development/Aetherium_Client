package club.aetherium.client.module.multiplayer

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.client.event.EventChat
import io.github.nevalackin.radbus.Listen
import java.awt.event.ActionEvent
import javax.swing.Timer

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "autoglhf", category = IMetadata.Category.MULTIPLAYER)
class ModuleAutoGLHF : AbstractModule() {
    private var lastTrigger: Long = 0
    private var shouldSend = true
    @Listen
    fun onChat(evt: EventChat) {
        if (state() && mc.currentServerData != null && mc.currentServerData.serverIP != null && System.currentTimeMillis() > lastTrigger + 1000L && evt.message.unformattedText.contains(
                "The game starts in "
            ) && !evt.message.unformattedText.contains(":") && shouldSend
        ) {
            val timeLeft = evt.message.unformattedText.replace("\\D+".toRegex(), "").toInt()
            if (timeLeft <= 10) {
                shouldSend = false
                val t = Timer((timeLeft + 1) * 1000) { event: ActionEvent? ->
                    mc.thePlayer.sendChatMessage("/achat GL HF!")
                    mc.ingameGUI.chatGUI.addToSentMessages("/achat GL HF!")
                    lastTrigger = System.currentTimeMillis()
                    shouldSend = true
                }
                t.isRepeats = false
                t.start()
            }
        }
    }
}