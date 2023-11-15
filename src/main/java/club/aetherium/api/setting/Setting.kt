package club.aetherium.api.setting

import club.aetherium.client.lang.Translator.translate
import lombok.AllArgsConstructor
import lombok.Getter
import lombok.Setter

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
abstract class Setting<T>(
    @Setter var value: T? = null,
    @Setter private var key: String? = null
) {
    val name: String
        get() = translate("setting.$key")
}
