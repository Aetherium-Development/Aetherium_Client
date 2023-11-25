package club.aetherium.client.render.layout

import club.aetherium.api.ui.framework.AbstractComponent


/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */

abstract class UIContainer(x:Float, y:Float, width:Float, height:Float) : AbstractComponent("", x, y, width, height, Runnable({}))
{
    val children = mutableListOf<AbstractComponent>()

    abstract fun performLayout()

    fun addElement(element: AbstractComponent) {
        children.add(element)
    }

    open fun render(nvg: Long) {
        children.forEach { it.render() }
    }
}