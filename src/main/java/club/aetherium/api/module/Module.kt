package club.aetherium.api.module

import club.aetherium.client.core.Aetherium
import club.aetherium.client.lang.Translator
import club.aetherium.client.render.animation.Animation
import club.aetherium.client.render.animation.Easing
import net.minecraft.client.Minecraft
import org.lwjgl.input.Mouse
import org.lwjgl.opengl.Display

abstract class Module(val key: String, val category: Category = Category.HUD) {
    var x = 0f
    var y = 0f
    var w = 0f
    var h = 0f

    private var state = false
    public val animation: Animation = Animation.make({ 1f }, { Easing.CUBIC_IN })
    protected val mc = Minecraft.getMinecraft()

    fun state() = state
    private fun onState(state:Boolean) {
        if(state) Aetherium.bus.subscribe(this)
        else Aetherium.bus.unsubscribe(this)
    }

    fun toggle() {
        state = !state
        onState(state)
    }

    abstract fun render(nvg:Boolean, delta:Float = 1f/Minecraft.getDebugFPS())
    abstract fun dummy(nvg:Boolean, delta:Float = 1f/Minecraft.getDebugFPS())

    fun hovered(): Boolean {
        val mouseX = Mouse.getX().toFloat()
        val mouseY = Display.getHeight() - Mouse.getY().toFloat()
        return mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h
    }

    fun name() = Translator.translate("module.name.$key")
    fun description() = Translator.translate("module.description.$key")
}

enum class Category(val key: String) {
    GENERAL("category.general"),
    HUD("category.hud"),
    MULTIPLAYER("category.multiplayer"),
    MISC("category.misc");

    fun formated():String {
        return Translator.translate(key)
    }
}