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
import club.aetherium.utils.GridBuilder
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
    private val gridBuilder = GridBuilder(60f, 60f, 6f, 3)

    constructor() {
        position.width = 60f * 3.2f
        position.height = 60f * 3.2f

        gridBuilder.increment()
        keys.add(Key(gridBuilder.offsetX,gridBuilder.offsetY,gridBuilder.width,gridBuilder.height,mc.gameSettings.keyBindForward,"W"))
        gridBuilder.increment()
        gridBuilder.increment()
        keys.add(Key(gridBuilder.offsetX,gridBuilder.offsetY,gridBuilder.width,gridBuilder.height,mc.gameSettings.keyBindLeft,"A"))
        gridBuilder.increment()
        keys.add(Key(gridBuilder.offsetX,gridBuilder.offsetY,gridBuilder.width,gridBuilder.height,mc.gameSettings.keyBindBack,"S"))
        gridBuilder.increment()
        keys.add(Key(gridBuilder.offsetX,gridBuilder.offsetY,gridBuilder.width,gridBuilder.height,mc.gameSettings.keyBindRight,"D"))
        gridBuilder.increment()
        gridBuilder.spacing = 0f
        gridBuilder.width = position.width
        keys.add(Key(gridBuilder.offsetX,gridBuilder.offsetY,gridBuilder.width,gridBuilder.height,mc.gameSettings.keyBindJump,"Space"))
        gridBuilder.spacing = 6f
        gridBuilder.width = 60f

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
        val renderer = MCTextRenderer()

        val animVal = anim.get()

        UI.render {
            UI.quad(x,y,w,h,0f,Paint.solid(ColorUtil.transition(Color(0,0,0,120),Color(255,255,255,120),animVal)))
        }
        MCTextRenderer.drawString(renderer,GameSettings.getKeyDisplayString(this.keyCode.keyCode),x+w/2f+1f, y+h/2f+1f, 24f,
            ColorUtil.transition(Color(255, 255, 255), Color(0, 0, 0), animVal))


        if(keyCode.isKeyDown)
            anim.setState(false)
        else
            anim.setState(true)
    }
}