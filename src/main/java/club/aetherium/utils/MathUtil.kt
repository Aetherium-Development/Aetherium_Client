package club.aetherium.utils

import kotlin.math.max
import kotlin.math.min

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
object MathUtil {
    fun clamp(value: Double, min: Double, max: Double): Float {
        return min(max(value, min), max).toFloat()
    }
}