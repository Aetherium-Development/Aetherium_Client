package club.aetherium.client.lang;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
public class Translator {
    private final ResourceBundle messages;

    public Translator(Locale locale) {
        messages = ResourceBundle.getBundle("assets/aetherium/lang/lang", locale);
    }

    public String translate(String key) {
        return messages.getString(key);
    }
}