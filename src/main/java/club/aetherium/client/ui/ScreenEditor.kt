package club.aetherium.client.ui

import club.aetherium.api.module.Module
import club.aetherium.api.ui.Screen
import club.aetherium.client.core.Aetherium
import club.aetherium.client.render.UI
import club.aetherium.client.render.paint.Paint
import club.aetherium.client.render.util.NVGWrapper
import club.aetherium.utils.DraggingHelper
import java.awt.Color

class ScreenEditor : Screen() {
    var selected:Module? = null
    val dragging = DraggingHelper()
    override fun init() {

    }

    override fun render(mx: Float, my: Float, delta: Float) {
        NVGWrapper.endFrame()
        Aetherium.moduleManager.forEach {
            val m = it
            if(m.state()) {
                UI.render { m.dummy(true) }
                m.dummy(false)

                UI.render {
                    UI.quad(m.x-4,m.y-4,m.w+8,m.h+8,8F, Paint.solid(Color(255, 255, 255, m.animation.get().toInt())).stroke(3F))
                }

                if(m.hovered())
                    m.animation.setState(true)
                else
                    m.animation.setState(false)
            }
        }

        if(selected != null) {
            dragging.setPosition(mx,my,{x -> selected?.x=(x)},{y -> selected?.y=(y)})
        }
    }

    override fun click(mx: Float, my: Float, btn: Int) {
       Aetherium.moduleManager.forEach {
            if(it.hovered() && btn == 0 && it.state()) {
                selected = it
                dragging.handlePress(mx,my,it.x,it.y)
            }
        }
    }

    override fun release(mx: Float, my: Float, btn: Int) {
        selected = null
    }

    override fun close() {

    }
}