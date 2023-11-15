package club.aetherium.client.ui.mainmenu.component

import club.aetherium.api.ui.framework.AbstractComponent
import club.aetherium.client.core.Aetherium
import club.aetherium.client.lang.Translator
import club.aetherium.client.render.UI
import club.aetherium.client.render.animation.Animation
import club.aetherium.client.render.animation.Easing
import club.aetherium.client.render.paint.Paint
import club.aetherium.client.render.util.NVGWrapper
import club.aetherium.utils.ColorUtil
import java.awt.Color


/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class GlowButtonComponent(text:String, x:Float, y:Float, onClick: ()->Unit) : AbstractComponent(text, x, y, 400f, 70f,
    onClick
) {
    val anim = Animation.make({240f},{Easing.QUAD_IN})

    override fun init() {}

    override fun render() {
        val c = Aetherium.themeManager.accentTheme.accentColor1
        UI.render {
            val animVal = anim.get()

            UI.quad(x,y,width,height,10f,Paint.solid(
                ColorUtil.transition(Aetherium.themeManager.uiTheme.primary,c,animVal)))

            if(hovered())
                anim.setState(false)
            else
                anim.setState(true)

            UI.text(Translator.translate("menu.button.$text"),x+width/2f,(y+height/2f)+1f,"medium",30f,Color(255, 255, 255),UI.Alignment.CENTER_MIDDLE)
        }
    }

    override fun action(button: Int) {
        if(button == 0 && hovered())
            onClick.run()
    }

    override fun release() {
    }

    override fun close() {
    }
}
