package club.aetherium.client.core

import club.aetherium.api.service.impl.ModuleManager
import club.aetherium.api.theme.ThemeManager
import io.github.nevalackin.radbus.Listen
import io.github.nevalackin.radbus.PubSub
import club.aetherium.client.event.Event
import club.aetherium.client.event.EventRender2D
import club.aetherium.client.render.UI
import club.aetherium.client.ui.ScreenEditor
import club.aetherium.client.ui.clickgui.ScreenClickGUI
import club.aetherium.utils.ChatInjectUtil
import club.aetherium.utils.MovementInputInjectHandlerUtil
import dev.tr7zw.entityculling.EntityCullingMod
import net.legacyfabric.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.Minecraft
import net.minecraft.client.settings.KeyBinding
import org.lwjgl.opengl.Display

object Aetherium {
    val binds = HashMap<String,KeyBinding>()
    val bus = PubSub.newInstance<Event>(::error)

    lateinit var moduleManager: ModuleManager;
    lateinit var themeManager: ThemeManager;

    val version: String = "2023.3a"

    private val mc = Minecraft.getMinecraft()

    fun init() {
        binds["clickgui"] = KeyBindingHelper.registerKeyBinding(KeyBinding("aetherium.binds.clickgui",66, "aetherium.binds.category"))

        moduleManager = ModuleManager()
        themeManager = ThemeManager()
    }

    fun postInit() {
        bus.subscribe(this)

        moduleManager.init()
        themeManager.init()
        UI.init()

        bus.subscribe(ChatInjectUtil())
        bus.subscribe(MovementInputInjectHandlerUtil())

        Display.setTitle("Aetherium Client (v$version)")

        bus.subscribe(EntityCullingMod.instance);

        Runtime.getRuntime().addShutdownHook(Thread { shutdown() })
    }

    private fun shutdown() {
        moduleManager.shutdown()
        themeManager.shutdown()
    }

    @Listen
    fun renderEvent(e: EventRender2D) {
        moduleManager.render();
        if(binds["clickgui"]!!.isPressed) {
            //mc.displayGuiScreen(ScreenEditor())
            mc.displayGuiScreen(ScreenClickGUI(mc.currentScreen))
        }
    }
}