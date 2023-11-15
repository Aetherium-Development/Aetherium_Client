package club.aetherium.client.render.paint

class Constrain private constructor(
    val x: Float,
    val y: Float,
    val x2: Float,
    val y2: Float
) {
    companion object {
        fun make(x: Float, y: Float, x2: Float, y2: Float): Constrain {
            return Constrain(x, y, x2, y2)
        }

        fun vertical(): Constrain {
            return Constrain(0f, 0f, -1f, 0f)
        }

        @JvmStatic
        fun horizontal(): Constrain {
            return Constrain(0f, 0f, 0f, -1f)
        }
    }
}
