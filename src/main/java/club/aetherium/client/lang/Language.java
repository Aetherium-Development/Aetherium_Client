package club.aetherium.client.lang;

import java.util.Locale;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
public class Language {
    private static Translator translator = new Translator(new Locale("en"));

    public static String translate(String key) {
        return translator.translate(key);
    }
}