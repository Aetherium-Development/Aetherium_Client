package club.aetherium.client.ui.screen.clickgui.page;

import club.aetherium.api.util.impl.font.IconHelper;
import lombok.Getter;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter
public enum Page {
    HOME(IconHelper.home),
    SETTINGS(IconHelper.cog),
    THEMES(IconHelper.paint_brush);

    Page(String name) {
        this.icon = name;
    }

    private final String icon;
}
