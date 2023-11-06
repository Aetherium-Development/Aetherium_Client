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
        addAccentTheme(new AccentTheme("Deep Blue", new Color(41, 98, 148), new Color(22, 58, 91)));
        addAccentTheme(new AccentTheme("Midnight Purple", new Color(55, 0, 85), new Color(30, 0, 47)));
        addAccentTheme(new AccentTheme("Forest Green", new Color(0, 63, 33), new Color(0, 35, 18)));
        addAccentTheme(new AccentTheme("Royal Burgundy", new Color(74, 0, 21), new Color(41, 0, 12)));
        addAccentTheme(new AccentTheme("Slate Gray", new Color(47, 53, 58), new Color(26, 30, 33)));
        addAccentTheme(new AccentTheme("Chocolate Brown", new Color(65, 30, 16), new Color(36, 16, 8)));
        addAccentTheme(new AccentTheme("Ocean Teal", new Color(0, 76, 80), new Color(0, 42, 44)));
        addAccentTheme(new AccentTheme("Charcoal Black", new Color(24, 24, 24), new Color(13, 13, 13)));
        addAccentTheme(new AccentTheme("Ruby Red", new Color(166, 22, 32), new Color(92, 12, 17)));
        this.accentTheme = accents.get("Deep Blue");
        this.primaryTheme = PrimaryTheme.Dark;
    }

    public void addAccentTheme(AccentTheme  accentTheme) {
        this.accents.put(accentTheme.getName(), accentTheme);
    }
}