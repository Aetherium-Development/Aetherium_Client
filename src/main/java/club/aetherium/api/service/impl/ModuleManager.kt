package club.aetherium.api.service.impl

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.service.Service
import club.aetherium.client.core.Aetherium.bus
import club.aetherium.client.module.general.*
import club.aetherium.client.module.multiplayer.*
import club.aetherium.client.module.hud.*
import club.aetherium.client.module.hud.ModuleToggleSprintSneak
import club.aetherium.client.module.misc.*
import club.aetherium.client.render.UI.render
import lombok.Getter

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter
class ModuleManager : Service() {
    public var classModuleHashMap = HashMap<Class<out AbstractModule>, AbstractModule>()
    public var stringModuleHashMap = HashMap<String, AbstractModule>()

    override fun init() {
        addModule(ModuleFPS())
        addModule(ModuleBloodParticles())
        addModule(ModuleCPS())
        addModule(ModuleClock())
        addModule(ModuleCombo())
        addModule(ModuleDayCounter())
        addModule(ModuleMemory())
        addModule(ModulePing())
        addModule(ModuleSaturationLevel())
        addModule(ModuleServerIP())
        addModule(ModuleSpeedometer())
        addModule(ModuleAutoFriend())
        addModule(ModuleAutoGG())
        addModule(ModuleAutoGLHF())
        addModule(ModuleMention())
        addModule(ModuleChat())
        addModule(ModuleAutoTip())
        addModule(ModuleItemPhysics())
        addModule(ModuleMinimalBobbing())
        addModule(ModuleNoHurtCamera())
        addModule(ModuleTNTTimer())
        addModule(ModuleMotionBlur())
        addModule(ModuleToggleSprintSneak())
        addModule(ModuleKeystrokes())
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