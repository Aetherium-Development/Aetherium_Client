package club.aetherium.client.ui.screen.clickgui.page;

import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.cosmetics.CosmeticsScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.home.HomeScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.ModulesScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.screenshots.ScreenshotsScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.settings.SettingsScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.themes.ThemesScreen;
import lombok.Getter;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter
public enum Page {
    HOME(new HomeScreen(), IconHelper.home),
    MODULES(new ModulesScreen(), IconHelper.boxes),
    SETTINGS(new SettingsScreen(), IconHelper.cog),
    THEMES(new ThemesScreen(), IconHelper.paint_brush);
//    SCREENSHOTS(new ScreenshotsScreen(), IconHelper.camera);

    Page(UIScreen screen, String name) {
        this.screen = screen;
        this.icon = name;
    }

    private final String icon;
    private final UIScreen screen;
}
