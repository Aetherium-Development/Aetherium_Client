package club.aetherium.client.module.multiplayer

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.client.event.EventChat
import club.aetherium.utils.SoundUtil.ring
import io.github.nevalackin.radbus.Listen

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "mention", category = IMetadata.Category.MULTIPLAYER)
class ModuleMention : AbstractModule() {
    private val lastTrigger: Long = 0
    @Listen
    fun onChat(ev: EventChat) {
        if (state()) {
            val messageParts = ev.message.unformattedText.split(" ".toRegex(), limit = 2).toTypedArray()
            if (messageParts.size > 1 && messageParts[1].contains(mc.session.username)) {
                ring()
            }
        }
    }
}