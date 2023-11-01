package club.aetherium.api.manager;

import club.aetherium.api.module.Module;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.hud.FPSModule;
import club.aetherium.client.modules.hud.PingModule;
import club.aetherium.client.modules.hud.CPSModule;
import club.aetherium.client.modules.hud.ClockModule;
import club.aetherium.client.modules.hud.XYZMod;
import club.aetherium.client.modules.hud.MemoryModule;
import club.aetherium.client.modules.hud.DayCounterModule;
import club.aetherium.client.modules.hud.ReachDisplayModule;
import club.aetherium.client.modules.hud.ServerIPModule;
import club.aetherium.client.modules.misc.FreelookMod;
import club.aetherium.client.modules.player.FullbrightModule;
import club.aetherium.client.modules.player.MotionBlurModule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */

public class ModuleManager {
    private final HashMap<String, Module> moduleNameMap = new HashMap<>();
    private final HashMap<Class<? extends Module>, Module> moduleClassMap = new HashMap<>();

    public ModuleManager() {
        addModule(new FPSModule());
        addModule(new PingModule());
        addModule(new MotionBlurModule());
        addModule(new FullbrightModule());
        addModule(new FreelookMod());
        addModule(new CPSModule());
        addModule(new ClockModule());
        addModule(new XYZMod());
        addModule(new MemoryModule());
        addModule(new DayCounterModule());
        addModule(new ReachDisplayModule());
        addModule(new ServerIPModule());

        moduleClassMap.values().forEach(m -> {
            AetheriumClient.getInstance().getEventManager().register(m);
        });
    }

    private void addModule(Module module) {
        moduleNameMap.put(module.getName(), module);
        moduleClassMap.put(module.getClass(), module);
    }

    public ArrayList<Module> getEnabledModules() {
        return moduleNameMap.values().stream().filter(Module::isEnabled).collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Module> getModules() {
        return new ArrayList<>(moduleNameMap.values());
    }

    public Module getModule(String name) {
        return moduleNameMap.get(name);
    }

    @SuppressWarnings("unchecked")
    public <T extends Module> T getModule(Class<T> clazz) {
        return (T) moduleClassMap.get(clazz);
    }
}