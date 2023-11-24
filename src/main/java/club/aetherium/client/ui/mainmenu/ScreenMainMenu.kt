package club.aetherium.client.ui.mainmenu

import club.aetherium.api.ui.Screen
import club.aetherium.client.render.UI
import club.aetherium.client.ui.mainmenu.component.GlowButtonComponent
import club.aetherium.utils.shader.GaussianBlur
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.GuiSelectWorld
import net.minecraft.util.ResourceLocation
import org.lwjgl.util.Display


/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class ScreenMainMenu : Screen() {
    private val buttons: ArrayList<GlowButtonComponent> = ArrayList();

    override fun init() {
        buttons.clear()

        buttons.add(GlowButtonComponent("singleplayer", 60f, org.lwjgl.opengl.Display.getHeight().minus(90f)) {
            Minecraft.getMinecraft().displayGuiScreen(GuiSelectWorld(this))
        })
    }

    override fun render(mx: Float, my: Float, delta: Float) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(ResourceLocation("aetherium", "image/bgblur.png"))
        UI.glImage(0f, 0f, org.lwjgl.opengl.Display.getWidth().toFloat(), org.lwjgl.opengl.Display.getHeight().toFloat(), 0f, 1f)

        buttons.forEach {
            it.render()
        }
    }

    override fun click(mx: Float, my: Float, btn: Int) {
        buttons.forEach {
            it.action(btn)
        }
    }

    override fun release(mx: Float, my: Float, btn: Int) {
        buttons.forEach {
            it.release()
        }
    }

    override fun close() {
        buttons.forEach {
            it.close()
        }
    }

    override fun key(character: Char, keycode: Int) {
    }
}