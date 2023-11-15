package club.aetherium.client.ui.mainmenu.component

import club.aetherium.api.ui.framework.AbstractComponent
import club.aetherium.client.core.Aetherium
import club.aetherium.client.render.UI
import club.aetherium.client.render.animation.Animation
import club.aetherium.client.render.animation.Easing
import club.aetherium.client.render.paint.Paint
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
    val anim = Animation.make({1F},{Easing.CUBIC_IN})

    override fun init() {}

    override fun render() {
        UI.render {
            UI.quad(x,y,width,height,10f,Paint.solid(
                ColorUtil.transition(Aetherium.themeManager.uiTheme.primary,Aetherium.themeManager.accentTheme.accentColor1,anim.get())))

            if(hovered())
                anim.setState(false)
            else
                anim.setState(true)

            UI.text(text,x+width/2f,(y+height/2f)+1f,"medium",30f,Color(255, 255, 255),UI.Alignment.CENTER_MIDDLE)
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
