package club.aetherium.api.service.impl

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.service.Service
import club.aetherium.client.core.Aetherium.bus
import club.aetherium.client.module.general.ModuleBloodParticles
import club.aetherium.client.module.hud.ModuleFPS
import club.aetherium.client.render.UI.render
import lombok.Getter

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter
class ModuleManager : Service() {
    val classModuleHashMap = HashMap<Class<out AbstractModule>, AbstractModule>()
    val stringModuleHashMap = HashMap<String, AbstractModule>()
    override fun init() {
        addModule(ModuleFPS())
        addModule(ModuleBloodParticles())
    }

    fun addModule(m: AbstractModule) {
        classModuleHashMap[m.javaClass] = m
        stringModuleHashMap[m.name] = m
        bus.subscribe(m)
    }

    fun <T : AbstractModule?> getModule(clazz: Class<T>): T? {
        return classModuleHashMap[clazz] as T?
    }

    fun render() {
        stringModuleHashMap.forEach { (k: String?, v: AbstractModule) ->
            render(
                Runnable { v.render() })
        }
    }
}