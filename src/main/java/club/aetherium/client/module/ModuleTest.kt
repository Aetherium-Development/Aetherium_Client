package club.aetherium.client.module

import club.aetherium.api.module.Category
import club.aetherium.api.module.Module
import club.aetherium.client.render.UI
import club.aetherium.client.render.paint.Paint
import club.aetherium.utils.IconHelper
import java.awt.Color

class ModuleTest : Module("test", "test", Category.GENERAL) {
    init {w = 100f;h = 100f;toggle()}

    override fun render(nvg: Boolean, delta: Float) {
        if(nvg) {
            UI.quad(x,y,w,h,10f, Paint.solid(Color(0x262626)))
            UI.quad(x,y,w,h,10f, Paint.gradient(Color(0x4CF6E8),Color(0x72EF5F)).stroke(4f))

            UI.text(IconHelper.edit,x+w/2f,y+h/2f,"icons",50f, Color.WHITE, UI.Alignment.CENTER_MIDDLE)
        }
    }

    override fun dummy(nvg: Boolean, delta: Float) {
        if(nvg) {
            UI.quad(x,y,w,h,10f, Paint.solid(Color(0x262626)))
            UI.quad(x,y,w,h,10f, Paint.gradient(Color(0xF67F4C),Color(0xEF5F5FF)).stroke(4f))

            UI.text(IconHelper.book,x+w/2f,y+h/2f,"icons",50f, Color.WHITE, UI.Alignment.CENTER_MIDDLE)
        }
    }
}