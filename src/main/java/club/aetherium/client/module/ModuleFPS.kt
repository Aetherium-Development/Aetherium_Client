package club.aetherium.client.module

import club.aetherium.api.module.Module
import club.aetherium.client.render.UI
import club.aetherium.client.render.paint.Paint
import net.minecraft.client.Minecraft
import java.awt.Color

class ModuleFPS : Module("fps") {
    init {w = 100f;h = 100f;toggle()}

    override fun render(nvg: Boolean, delta: Float) {
        if(nvg) {
            val text = "${Minecraft.getDebugFPS()} FPS"
            h = 45f
            w = UI.textWidth(text, "medium", 25f) + 30
            UI.quad(x,y,w,h,10f, Paint.solid(Color(0x262626)))
            UI.text(text,x+w/2f,y+h/2f+1f,"medium",25f, Color.WHITE, UI.Alignment.CENTER_MIDDLE)
        }
    }

    override fun dummy(nvg: Boolean, delta: Float) {
        if(nvg) {
            val text = "920 FPS"
            h = 45f
            w = UI.textWidth(text, "medium", 25f) + 30
            UI.quad(x,y,w,h,10f, Paint.solid(Color(0x262626)))
            UI.text(text,x+w/2f,y+h/2f+1f,"medium",25f, Color.WHITE, UI.Alignment.CENTER_MIDDLE)
        }}
}