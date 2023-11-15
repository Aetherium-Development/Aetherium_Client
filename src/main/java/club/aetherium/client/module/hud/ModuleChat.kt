package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.setting.type.BooleanSetting
import club.aetherium.api.setting.type.ColorSetting
import club.aetherium.client.event.EventChat
import io.github.nevalackin.radbus.Listen
import net.minecraft.util.EnumChatFormatting
import java.awt.Color

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "chat", category = IMetadata.Category.HUD)
class ModuleChat : AbstractModule() {
    @JvmField
    var color: ColorSetting?
    @JvmField
    var shadow: BooleanSetting?
    var compactChat: BooleanSetting?
    @JvmField
    var smoothChat: BooleanSetting?
    private var lastMessage = ""
    private var line = 0
    private var amount = 0

    init {
        INSTANCE = this
        color = addSetting(ColorSetting(Color(0, 0, 0, 100), "color"))
        shadow = addSetting(BooleanSetting(true, "shadow"))
        compactChat = addSetting(BooleanSetting(true, "compactchat"))
        smoothChat = addSetting(BooleanSetting(true, "smoothchat"))
    }

    @Listen
    fun chat(event: EventChat) {
        if (!state()) return
        if (compactChat?.value?.equals(false) == true) return
        val guiNewChat = mc.ingameGUI.chatGUI
        if (lastMessage == event.message.unformattedText) {
            guiNewChat.deleteChatLine(line)
            amount++
            lastMessage = event.message.unformattedText
            event.message.appendText(EnumChatFormatting.GRAY.toString() + " (x" + amount + ")")
        } else {
            amount = 1
            lastMessage = event.message.unformattedText
        }
        line++
        if (!event.cancelled) {
            guiNewChat.printChatMessageWithOptionalDeletion(event.message, line)
        }
        if (line > 256) {
            line = 0
        }
        event.cancelled = true
    }

    companion object {
        lateinit var INSTANCE: ModuleChat
    }
}