package club.aetherium.api.theme

import java.awt.Color

enum class UITheme(val primary: Color, val secondary: Color, val tertiary: Color, val foreground: Color) {
    DEFAULT(Color(20, 20, 20), Color(50, 50, 50), Color(52, 56, 64), Color(0, 0, 0)),
    DARK(Color(30, 30, 30), Color(40, 40, 40), Color(46, 49, 55), Color(220, 220, 220)),
    LIGHT(Color(240, 240, 240), Color(200, 200, 200), Color(210, 210, 210), Color(30, 30, 30)),
    MIDNIGHT_BLUE(Color(0, 0, 40), Color(0, 0, 80), Color(52, 56, 64), Color(220, 220, 220)),
    MIDNIGHT_DARK(Color(10, 10, 10), Color(20, 20, 20), Color(30, 30, 30), Color(220, 220, 220)),
    LIGHT_BLUE(Color(173, 216, 230), Color(135, 206, 250), Color(135, 206, 250), Color(30, 30, 30)),
    PINK(Color(255, 182, 193), Color(255, 105, 180), Color(255, 192, 203), Color(30, 30, 30))

}
