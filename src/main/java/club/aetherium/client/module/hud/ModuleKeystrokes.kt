package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.client.event.EventRender2D
import club.aetherium.client.render.MCTextRenderer
import club.aetherium.client.render.UI
import club.aetherium.client.render.animation.Animation
import club.aetherium.client.render.animation.Easing
import club.aetherium.client.render.paint.Paint
import club.aetherium.utils.ColorUtil
import io.github.nevalackin.radbus.Listen
import net.minecraft.client.settings.GameSettings
import net.minecraft.client.settings.KeyBinding
import java.awt.Color


/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "keystrokes", category = IMetadata.Category.MULTIPLAYER)
class ModuleKeystrokes : AbstractModule {
    val keys: ArrayList<Key> = ArrayList()

    constructor() {
        position.width = 60f * 3.2f
        position.height = 60f * 3.2f

        keys.add(Key(position.width/2f-30f,0f,60f,60f,mc.gameSettings.keyBindForward,"W"))
        keys.add(Key(0f,65f,60f,60f,mc.gameSettings.keyBindLeft,"A"))
        keys.add(Key(65f,65f,60f,60f,mc.gameSettings.keyBindBack,"S"))
        keys.add(Key(62f*2f+6f,65f,60f,60f,mc.gameSettings.keyBindRight,"D"))

        keys.forEach {
            it.init()
        }
    }

    @Listen
    fun onRender(render2d: EventRender2D) {
        if(render2d.nvg) {
            keys.forEach {
                it.x = this.position.x + it.xW
                it.y = this.position.y + it.yW
                it.render()
            }
        }
    }
}

class Key(var x:Float,var y:Float,var w:Float,var h:Float,val keyCode: KeyBinding, val name: String) {
    private val anim: Animation = Animation.make({190f},{Easing.QUAD_IN})
    public var xW = x
    public var yW = y
    public var wW = w
    public var hW = h

    fun init() {
        anim.setState(true)
    }

    fun render() {
        val animVal = anim.get()

        UI.render {
            UI.quad(x,y,w,h,0f,Paint.solid(ColorUtil.transition(Color(0,0,0,120),Color(255,255,255,120),animVal)))
        }

        val renderer = MCTextRenderer()

        if(keyCode.isKeyDown) {
            anim.setState(false)
//            UI.text(GameSettings.getKeyDisplayString(this.keyCode.keyCode),x+w/2f,y+h/2f,"medium",30f,Color(0, 0, 0),UI.Alignment.CENTER_MIDDLE)
            MCTextRenderer.drawString(renderer,GameSettings.getKeyDisplayString(this.keyCode.keyCode),x+w/2f+1f, y+h/2f+1f, 24f, Color(0, 0, 0))
        } else {
            anim.setState(true)
//            UI.text(GameSettings.getKeyDisplayString(this.keyCode.keyCode),x+w/2f,y+h/2f,"medium",30f,Color(255, 255, 255),UI.Alignment.CENTER_MIDDLE)
            MCTextRenderer.drawString(renderer,GameSettings.getKeyDisplayString(this.keyCode.keyCode),x+w/2f+1f, y+h/2f+1f, 24f, Color(255, 255, 255))
        }
    }
}