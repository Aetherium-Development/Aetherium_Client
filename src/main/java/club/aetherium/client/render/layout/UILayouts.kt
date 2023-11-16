package club.aetherium.client.render.layout


/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */


class UIRowLayout(x: Float, y: Float, width: Float, height: Float, private val spacing: Float) : UIContainer(x, y, width, height) {
    override fun performLayout() {
        var currentX = x
        children.forEach {
            it.x = currentX
            it.y = y
            currentX += it.width + spacing
        }
    }
}

class UIGridLayout(x: Float, y: Float, width: Float, height: Float, private val spacing: Float, private val columns: Int) : UIContainer(x, y, width, height) {
    override fun performLayout() {
        val cellWidth = width / columns
        var currentX = x
        var currentY = y

        children.forEachIndexed { index, element ->
            val col = index % columns
            val row = index / columns

            element.x = currentX + col * cellWidth
            element.y = currentY + row * element.height

            if (col == columns - 1) {
                currentX = x
                currentY += (element.height + spacing)
            } else {
                currentX += (cellWidth + spacing)
            }
        }
    }
}