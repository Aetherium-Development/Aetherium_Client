package club.aetherium.utils.window

import org.lwjgl.opengl.Display

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class WindowUtility {
    fun getWindow(title: String, w: Float, h: Float): Window? {
        if (windows.containsKey(title)) return windows[title]
        windows[title] = Window(w, h)
        return windows[title]
    }

    class Window(var w: Float, var h: Float) {
        var x: Float
        var y: Float

        init {
            x = Display.getWidth() / 2f - w / 2f
            y = Display.getHeight() / 2f - h / 2f
        }
    }

    companion object {
        var windows = HashMap<String, Window>()
    }
}