package club.aetherium.client.core

import io.github.nevalackin.radbus.Listen
import io.github.nevalackin.radbus.PubSub
import club.aetherium.client.event.Event
import club.aetherium.client.event.EventRender2D
import club.aetherium.client.module.ModuleTest
import club.aetherium.client.render.UI
import club.aetherium.client.ui.ScreenEditor
import club.aetherium.api.module.ModuleManager
import net.legacyfabric.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.Minecraft
import net.minecraft.client.settings.KeyBinding

object Aetherium {
    val moduleManager = ModuleManager()
    val binds = HashMap<String,KeyBinding>()
    val bus = PubSub.newInstance<Event>(::error)
    private val mc = Minecraft.getMinecraft()
    fun init() {
        binds["clickgui"] = KeyBindingHelper.registerKeyBinding(KeyBinding("aetherium.binds.clickgui",66, "aetherium.binds.category"))
    }

    fun postInit() {
        bus.subscribe(this)
        UI.init()
        moduleManager+ModuleTest()
    }

    @Listen
    fun renderEvent(e:EventRender2D) {
        if(binds["clickgui"]!!.isPressed) {
            mc.displayGuiScreen(ScreenEditor())
        }

        moduleManager.render()
    }
}