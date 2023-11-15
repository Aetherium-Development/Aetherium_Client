package club.aetherium.api.service.impl;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.service.Service;
import club.aetherium.client.module.ModuleFPS;
import club.aetherium.client.render.UI;
import lombok.Getter;

import java.util.HashMap;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter
public class ModuleManager extends Service {
    public final HashMap<Class<? extends AbstractModule>, AbstractModule> classModuleHashMap = new HashMap<>();
    public final HashMap<String, AbstractModule> stringModuleHashMap = new HashMap<>();

    @Override
    public void init() {
        addModule(new ModuleFPS());
    }

    public void addModule(AbstractModule m) {
        classModuleHashMap.put(m.getClass(), m);
        stringModuleHashMap.put(m.getName(), m);
    }

    public <T extends AbstractModule> T getModule(Class<T> clazz) {
        return (T) classModuleHashMap.get(clazz);
    }

    public void render() {
        stringModuleHashMap.forEach((k, v) -> {
            UI.INSTANCE.render(v::render);
        });
    }
}