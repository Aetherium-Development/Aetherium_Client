package club.aetherium.client.module.multiplayer

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.client.event.EventChat
import io.github.nevalackin.radbus.Listen
import java.util.regex.Pattern

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "autofriend", category = IMetadata.Category.MULTIPLAYER)
class ModuleAutoFriend : AbstractModule() {
    private val pattern: Pattern

    init {
        pattern =
            Pattern.compile("§m----------------------------------------------------Friend request from (?<name>.+)\\[ACCEPT\\] - \\[DENY\\] - \\[IGNORE\\].*")
    }

    @Listen
    fun onChat(evt: EventChat) {
        if (state() && mc.currentServerData != null && mc.currentServerData.serverIP != null) {
            val matcher = pattern.matcher(evt.message.unformattedText.replace("\n", ""))
            if (matcher.matches()) {
                var name = matcher.group("name")
                if (name.startsWith("[")) {
                    name = name.substring(name.indexOf("] ") + 2)
                }
                mc.thePlayer.sendChatMessage("/friend accept $name")
            }
        }
    }
}