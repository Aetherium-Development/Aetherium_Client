package club.aetherium.api.theme

import club.aetherium.api.service.Service

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class ThemeManager : Service() {
    public var uiTheme: UITheme = UITheme.DEFAULT
    public var accentTheme: AccentTheme = AccentTheme.BLUE
    override fun init() {
        // TODO load themes from config
    }

    override fun shutdown() {
        // TODO save themes to config
    }
}