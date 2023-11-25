package club.aetherium.client.ui

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.ui.Screen
import club.aetherium.client.core.Aetherium
import club.aetherium.client.render.UI
import club.aetherium.client.render.paint.Paint
import club.aetherium.client.render.util.NVGWrapper
import club.aetherium.utils.DraggingHelper
import java.awt.Color

class ScreenEditor : Screen() {
    var selected: AbstractModule? = null
    val dragging = DraggingHelper()
    override fun init() {

    }

    override fun render(mx: Float, my: Float, delta: Float) {
        NVGWrapper.endFrame()
        Aetherium.moduleManager.stringModuleHashMap.values.forEach {
            val m = it

            if(m.state()) {
                UI.render { m.render() }

                if(m.hovered())
                    UI.render {
                        UI.quad(m.position.x-4,m.position.y-4,m.position.width+8,m.position.height+8,8F, Paint.solid(Color(255, 255, 255)).stroke(3F))
                    }
            }
        }

        if(selected != null) {
            dragging.setPosition(mx,my,{x -> selected?.position?.x=x },{ y -> selected?.position?.y=(y)})
        }
    }

    override fun click(mx: Float, my: Float, btn: Int) {
       Aetherium.moduleManager.classModuleHashMap.forEach {
            if(it.value.hovered() && btn == 0 && it.value.state()) {
                selected = it.value
                dragging.handlePress(mx,my,it.value.position.x,it.value.position.y)
            }
        }
    }

    override fun release(mx: Float, my: Float, btn: Int) {
        selected = null
    }

    override fun close() {

    }

    override fun key(character: Char, keycode: Int) {

    }
}