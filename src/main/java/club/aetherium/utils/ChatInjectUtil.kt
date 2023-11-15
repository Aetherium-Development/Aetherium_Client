package club.aetherium.utils

import club.aetherium.client.core.Aetherium.bus
import club.aetherium.client.event.EventTick
import club.aetherium.client.ui.ScreenBetterChat
import club.aetherium.mixin.client.render.IMixinGuiIngame
import io.github.nevalackin.radbus.Listen
import net.minecraft.client.Minecraft

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class ChatInjectUtil {
    @Listen
    fun tick(event: EventTick?) {
        bus.unsubscribe(this)
        (Minecraft.getMinecraft().ingameGUI as IMixinGuiIngame).`aetherium$setPersistantChatGUI`(
            ScreenBetterChat(
                Minecraft.getMinecraft()
            )
        )
    }
}