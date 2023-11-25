package club.aetherium.api.ui.framework

import org.lwjgl.input.Mouse
import org.lwjgl.opengl.Display


/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
abstract class AbstractComponent(var text:String, var x:Float, var y:Float, var width:Float, var height:Float, val onClick:Runnable) {

    open fun init() {}
    open fun render() {}
    open fun action(button: Int) {}
    open fun release() {}
    open fun close() {}
    open fun key(character: Char, keycode: Int) {}

    open fun click(btn: Int) {
        if(hovered()) {
            action(btn)
        }
    }

    protected fun hovered():Boolean {
        return Mouse.getX().toFloat() > x && Mouse.getX().toFloat() < x + width && Display.getHeight().minus(Mouse.getY().toFloat()) > y && Display.getHeight().minus(Mouse.getY().toFloat()) < y + height
    }
}