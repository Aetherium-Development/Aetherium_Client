package club.aetherium.client.lang

import net.minecraft.client.resources.I18n

object Translator {
    @JvmStatic fun translate(key: String): String {
        return I18n.format("aetherium.$key")
    }
}