package club.aetherium.api.theme;

import lombok.Getter;

import java.awt.*;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter
public enum PrimaryTheme {
    Dark(new Color(20, 22, 26), new Color(3, 3, 3), new Color(255, 255, 255), new Color(235, 235, 235)),
    //Light(new Color(254, 254, 254), new Color(238, 238, 238), new Color(54, 54, 54), new Color(107, 117, 129)),
    Valley(new Color(0x1E1E1F), new Color(0x282829), new Color(0xBFC7CF), new Color(0xBFC8FC)),
    ValleyContrast(new Color(0x1E1E1F), new Color(0x100F0F), new Color(0xBFC7CF), new Color(0xBFC8FC)),
    MidnightBlue(new Color(22, 28, 41), new Color(27, 36, 52), new Color(157, 175, 211), new Color(116, 131, 164)),
    MidnightDark(new Color(47, 54, 61), new Color(36, 41, 46), new Color(255, 255, 255), new Color(235, 235, 235)),
    PinkBlue(new Color(24, 25, 38), new Color(36, 39, 58), new Color(202, 211, 245), new Color(245, 189, 230));

    PrimaryTheme(Color primary, Color secondary, Color foreground, Color tertiary) {
        this.primary = primary;
        this.secondary = secondary;
        this.tertiary = tertiary;
        this.foreground = foreground;
    }

    private final Color primary;
    private final Color secondary;
    private final Color tertiary;
    private final Color foreground;
}