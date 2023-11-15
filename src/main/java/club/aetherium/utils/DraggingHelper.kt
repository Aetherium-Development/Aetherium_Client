package club.aetherium.utils

import java.util.function.Consumer

class DraggingHelper {
    private var dragX = 0f
    private var dragY = 0f
    fun handlePress(mx: Float, my: Float, dragX: Float, dragY: Float) {
        this.dragX = dragX - mx
        this.dragY = dragY - my
    }

    fun setPosition(mx: Float, my: Float, setX: Consumer<Float>, setY: Consumer<Float>) {
        setX.accept(mx + dragX)
        setY.accept(my + dragY)
    }
}