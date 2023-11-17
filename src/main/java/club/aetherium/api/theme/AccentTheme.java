package club.aetherium.api.theme;

import lombok.Getter;

import java.awt.*;

/**
 * Accent Theme Record
 *
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter
public class AccentTheme {
    private final String name;
    private final Color color1, color2;

    public AccentTheme(String name, Color color1, Color color2) {
        this.name = name;
        this.color1 = color1;
        this.color2 = color2;
    }
}