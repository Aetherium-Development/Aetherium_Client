package club.aetherium.client.render.paint

import club.aetherium.client.render.paint.Constrain.Companion.horizontal
import java.awt.Color

class Paint {
    var fillMode: FillMode private set
    var c1: Color private set
    var c2: Color? = null
        private set
    var constrain: Constrain? = null
        private set
    var strokeWidth = 0f
        private set

    private constructor(color: Color, mode: FillMode) {
        c1 = color
        fillMode = mode
    }

    private constructor(from: Color, to: Color, constrain: Constrain, mode: FillMode) {
        c1 = from
        c2 = to
        fillMode = mode
        this.constrain = constrain
    }

    fun stroke(width: Float): Paint {
        fillMode = FillMode.STROKE
        strokeWidth = width
        return this
    }

    companion object {
        fun solid(color: Color): Paint {
            return Paint(color, FillMode.SOLID)
        }
        fun gradient(from: Color, to: Color, constrain: Constrain = horizontal()): Paint {
            return Paint(from, to, constrain, FillMode.SOLID)
        }
        fun blur(): Paint {
            return Paint(Color.WHITE, FillMode.BLUR)
        }
    }
}
