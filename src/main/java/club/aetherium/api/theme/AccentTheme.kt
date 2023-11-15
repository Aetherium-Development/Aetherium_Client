package club.aetherium.api.theme

import java.awt.Color

enum class AccentTheme(val accentColor1: Color, val accentColor2: Color, val accentColor3: Color) {
    LIGHT_PINK(Color(255, 182, 193), Color(255, 223, 231), Color(255, 255, 255)),
    PINK(Color(255, 105, 180), Color(255, 182, 193), Color(255, 223, 231)),
    LIGHT_BLUE(Color(173, 216, 230), Color(197, 225, 242), Color(255, 255, 255)),
    BLUE(Color(0, 0, 255), Color(135, 206, 250), Color(173, 216, 230)),
    DARK_BLUE(Color(0, 0, 139), Color(70, 130, 180), Color(100, 149, 237)),
    MIDNIGHT_BLUE(Color(25, 25, 112), Color(0, 0, 128), Color(70, 130, 180)),
    MIDNIGHT_BLACK(Color(0, 0, 0), Color(34, 34, 34), Color(70, 70, 70)),
    CHARCOAL(Color(34, 34, 34), Color(64, 64, 64), Color(128, 128, 128)),
    GRAY(Color(128, 128, 128), Color(169, 169, 169), Color(192, 192, 192))

}
