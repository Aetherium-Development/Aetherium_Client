package club.aetherium.api.module.annotation;

import club.aetherium.client.lang.Translator;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface IMetadata {
    String key();
    Category category();

    public static enum Category {
        GENERAL("general"),
        HUD("hud"),
        MULTIPLAYER("multiplayer"),
        MISC("misc");

        Category(String key) {
            this.key = key;
        }

        private final String key;

        public String getTranslationKey() {
            return Translator.translate("category." + key);
        }
    }
}
