package club.aetherium.api.module;

import club.aetherium.client.module.ModuleTest
import club.aetherium.client.render.UI
import club.aetherium.client.ui.ScreenEditor
import net.minecraft.client.Minecraft
import kotlin.collections.LinkedHashMap


class ModuleManager() {
    private val modules = LinkedHashMap<Class<*>, Module>()

    init {
        registerModules()
    }

    operator fun plus(module: Module): ModuleManager {
        modules[module.javaClass] = module
        return this
    }

    fun render() {
        modules.forEach {
            if(it.value.state() && Minecraft.getMinecraft().currentScreen !is ScreenEditor) {
                val m = it
                UI.render { m.value.render(true) }
                m.value.render(false)
            }
        }
    }

    private fun registerModules() {
        this+ModuleTest()
    }

    operator fun <T : Module> get(clazz: Class<T>): T {
        return modules[clazz] as T
    }

    fun forEach(consumer: (Module) -> Unit) {
        modules.values.forEach(consumer)
    }
}

