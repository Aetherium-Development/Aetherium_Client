package club.aetherium.utils

import java.awt.Color

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
object ColorUtil {
    fun transition(c1: Color, c2: Color, prog: Number): Color {
        val progress: Double = if (prog.toDouble() > 1.0) 1.0 else if (prog.toDouble() < 0.0) 0.0 else prog.toDouble()
        val redDiff: Int = c1.red - c2.red
        val greenDiff: Int = c1.green - c2.green
        val blueDiff: Int = c1.blue - c2.blue
        val alphaDiff: Int = c1.alpha - c2.alpha
        val newRed: Int = (c2.red + (redDiff * progress).toInt())
        val newGreen: Int = (c2.green + (greenDiff * progress).toInt())
        val newBlue: Int = (c2.blue + (blueDiff * progress).toInt())
        val newAlpha: Int = (c2.alpha + (alphaDiff * progress).toInt())
        return Color(newRed, newGreen, newBlue, newAlpha)
    }
}
