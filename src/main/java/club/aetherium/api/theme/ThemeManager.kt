package club.aetherium.api.theme

import club.aetherium.api.service.Service

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class ThemeManager : Service() {
    private var uiTheme: UITheme? = null
    private var accentTheme: AccentTheme? = null
    override fun init() {
        // TODO load themes from config
        uiTheme = UITheme.DEFAULT
        accentTheme = AccentTheme.LIGHT_PINK
    }

    override fun shutdown() {
        // TODO save themes to config
    }
}