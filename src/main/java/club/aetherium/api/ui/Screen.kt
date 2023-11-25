package club.aetherium.api.ui

import club.aetherium.client.render.UI
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiScreen
import org.lwjgl.input.Mouse
import org.lwjgl.opengl.Display

abstract class Screen(val pauseGame:Boolean = false) : GuiScreen() {
    abstract fun init()
    abstract fun render(mx:Float,my:Float,delta:Float)
    abstract fun click(mx:Float,my:Float,btn:Int)
    abstract fun release(mx:Float,my:Float,btn:Int)
    abstract fun close()
    abstract fun key(character: Char, keycode: Int)

    override fun initGui() {
        super.initGui()
        init()
    }

    override fun drawScreen(mx: Int, my: Int, ticks: Float) {
        super.drawScreen(mx, my, ticks)
        val mouseX = Mouse.getX().toFloat()
        val mouseY = Display.getHeight() - Mouse.getY().toFloat()
        UI.render {
            render(mouseX, mouseY, 1f / Minecraft.getDebugFPS())
        }
    }

    override fun mouseClicked(mx: Int, my: Int, btn: Int) {
        super.mouseClicked(mx, my, btn)
        val mouseX = Mouse.getX().toFloat()
        val mouseY = Display.getHeight() - Mouse.getY().toFloat()
        click(mouseX,mouseY,btn)
    }

    override fun mouseReleased(mx: Int, my: Int, btn: Int) {
        super.mouseReleased(mx, my, btn)
        val mouseX = Mouse.getX().toFloat()
        val mouseY = Display.getHeight() - Mouse.getY().toFloat()
        release(mouseX,mouseY,btn)
    }

    override fun keyTyped(p_73869_0_: Char, typedChar: Int) {
        super.keyTyped(p_73869_0_, typedChar)
        key(p_73869_0_,typedChar)
    }

    override fun onGuiClosed() {
        super.onGuiClosed()
        close()
    }

    override fun doesGuiPauseGame() = pauseGame
}