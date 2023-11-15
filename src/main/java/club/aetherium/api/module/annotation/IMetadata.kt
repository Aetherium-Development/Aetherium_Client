package club.aetherium.api.module.annotation

import club.aetherium.client.lang.Translator.translate

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Retention(AnnotationRetention.RUNTIME)
annotation class IMetadata(val key: String, val category: Category) {
    enum class Category(private val key: String) {
        GENERAL("general"),
        HUD("hud"),
        MULTIPLAYER("multiplayer"),
        MISC("misc");

        val translationKey: String
            get() = translate("category.$key")
    }
}
