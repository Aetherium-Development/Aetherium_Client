package club.aetherium.api.setting;

import club.aetherium.client.lang.Translator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter @AllArgsConstructor
public abstract class Setting<T> {
    private T value;
    private String name;

    public String getName() {
        return Translator.translate("setting." + name);
    }
}