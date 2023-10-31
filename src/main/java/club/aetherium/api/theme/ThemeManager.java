package club.aetherium.api.theme;

import lombok.Getter;
import lombok.Setter;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.HashMap;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class ThemeManager {
    private PrimaryTheme primaryTheme;
    private AccentTheme accentTheme;

    private HashMap<String, AccentTheme> accents = new HashMap<>();

    public ThemeManager() {
        addAccentTheme(new AccentTheme("Deep Blue", new Color(41, 98, 148), new Color(28, 71, 109)));
        addAccentTheme(new AccentTheme("Azure Sky Blue", new Color(135, 206, 235), new Color(89, 186, 232)));
        addAccentTheme(new AccentTheme("Melon Green", new Color(173, 247, 115), new Color(128, 243, 147)));
        addAccentTheme(new AccentTheme("Ruby Red", new Color(237, 71, 71), new Color(204, 60, 60)));
        addAccentTheme(new AccentTheme("Golden Sunset", new Color(255, 204, 102), new Color(255, 179, 71)));
        addAccentTheme(new AccentTheme("Lavender Bliss", new Color(182, 132, 201), new Color(155, 108, 186)));
        addAccentTheme(new AccentTheme("Tangerine Dream", new Color(255, 160, 71), new Color(255, 131, 45)));
        addAccentTheme(new AccentTheme("Forest Green", new Color(58, 142, 59), new Color(39, 97, 40)));
        addAccentTheme(new AccentTheme("Violet Garden", new Color(163, 104, 199), new Color(138, 80, 179)));
        addAccentTheme(new AccentTheme("Lemon Zest", new Color(255, 222, 89), new Color(255, 193, 7)));
        addAccentTheme(new AccentTheme("Pink Petal", new Color(255, 160, 181), new Color(255, 121, 143)));
        this.accentTheme = accents.get("Deep Blue");
        this.primaryTheme = PrimaryTheme.Dark;
    }

    public void addAccentTheme(AccentTheme  accentTheme) {
        this.accents.put(accentTheme.getName(), accentTheme);
    }
}