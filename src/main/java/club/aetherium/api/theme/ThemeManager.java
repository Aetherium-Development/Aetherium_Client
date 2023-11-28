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
        addAccentTheme(new AccentTheme("Blue", new Color(0x1c2e57), new Color(0x0d1e3b)));
        addAccentTheme(new AccentTheme("Purple", new Color(0x3a3780), new Color(0x453a6b)));
        addAccentTheme(new AccentTheme("Pink", new Color(0xd77cc5), new Color(0xfbb5f4)));
        addAccentTheme(new AccentTheme("Pastel #1", new Color(0x91b9ff), new Color(0x8da4d8)));
        addAccentTheme(new AccentTheme("Pastel #2", new Color(0xc97171), new Color(0xb081b7)));
        addAccentTheme(new AccentTheme("Light Pink", new Color(0xff94b7), new Color(0xff6183)));
        addAccentTheme(new AccentTheme("Hot Pink", new Color(0xd46b89), new Color(0xb94d70)));
        addAccentTheme(new AccentTheme("Tenacity", new Color(0x91b9ff), new Color(0xfbb5f4)));
        addAccentTheme(new AccentTheme("Dark Blue", new Color(0x201a47), new Color(0x332971)));
        addAccentTheme(new AccentTheme("Charcoal", new Color(0x222a30), new Color(0x2b2c36)));
        addAccentTheme(new AccentTheme("Violet", new Color(0x6f597a), new Color(0x624b6e)));

        this.accentTheme = accents.get("Blue");
        this.primaryTheme = PrimaryTheme.Dark;
    }

    public void addAccentTheme(AccentTheme  accentTheme) {
        this.accents.put(accentTheme.getName(), accentTheme);
    }
}