package club.aetherium.api.setting;

import club.aetherium.client.lang.Translator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter @Setter @AllArgsConstructor
public abstract class Setting<T> {
    private T value;
    private final String key;

    public String getName() {
        return Translator.translate("setting." + key);
    }
}