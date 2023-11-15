package club.aetherium.client.render

import net.minecraft.client.Minecraft
import net.minecraft.client.gui.ScaledResolution
import net.minecraft.client.renderer.GlStateManager
import java.awt.Color

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
class MCTextRenderer {
    private val mc = Minecraft.getMinecraft()

    fun drawUncentered(text: String?, x: Float, y: Float, size: Float, color: Color) {
        var x = x
        var y = y
        if (y % 0.5f == 0f) {
            y += 0.1f
        }
        val scale = size / 8
        GlStateManager.pushMatrix()
        val window = ScaledResolution(mc)
        GlStateManager.scale(1.0 / window.scaleFactor, 1.0 / window.scaleFactor, 1.0)
        GlStateManager.scale(scale, scale, size)
        x /= scale
        y /= scale
        mc.fontRendererObj.drawString(text, x.toInt(), y.toInt() - mc.fontRendererObj.FONT_HEIGHT / 2, color.getRGB())
        GlStateManager.popMatrix()
        GlStateManager.color(1f, 1f, 1f, 1f)
    }

    fun getStringWidth(text: String?, size: Float): Int {
        val scale = size / 8
        GlStateManager.pushMatrix()
        val window = ScaledResolution(mc)
        GlStateManager.scale(1.0 / window.scaleFactor, 1.0 / window.scaleFactor, 1.0)
        GlStateManager.scale(scale, scale, size)
        val f = mc.fontRendererObj.getStringWidth(text)
        GlStateManager.popMatrix()
        return f
    }

    fun drawStringWithShadow(text: String?, x: Float, y: Float, size: Float, color: Color) {
        var x = x
        var y = y
        if (y % 0.5f == 0f) {
            y += 0.1f
        }
        val scale = size / 8
        GlStateManager.pushMatrix()
        val window = ScaledResolution(mc)
        GlStateManager.scale(1.0 / window.scaleFactor, 1.0 / window.scaleFactor, 1.0)
        GlStateManager.scale(scale, scale, size)
        x /= scale
        y /= scale
        mc.fontRendererObj.drawString(
            text,
            (x.toInt() - mc.fontRendererObj.getStringWidth(text) / 2).toFloat(),
            (y.toInt() - mc.fontRendererObj.FONT_HEIGHT / 2).toFloat(),
            color.getRGB(),
            true
        )
        GlStateManager.popMatrix()
        GlStateManager.color(1f, 1f, 1f, 1f)
    }

    fun drawChromaString(text: String, x: Float, y: Float, size: Float, shadow: Boolean) {
        var x = x
        var y = y
        if (y % 0.5f == 0f) {
            y += 0.1f
        }
        val scale = size / 8
        GlStateManager.pushMatrix()
        val window = ScaledResolution(mc)
        GlStateManager.scale(1.0 / window.scaleFactor, 1.0 / window.scaleFactor, 1.0)
        GlStateManager.scale(scale, scale, size)
        x /= scale
        y /= scale
        drawChroma(
            text,
            (x.toInt() - mc.fontRendererObj.getStringWidth(text) / 2).toFloat(),
            (y.toInt() - mc.fontRendererObj.FONT_HEIGHT / 2).toFloat(),
            shadow
        )
        GlStateManager.popMatrix()
        GlStateManager.color(1f, 1f, 1f, 1f)
    }

    private fun drawChroma(string: String, x: Float, y: Float, shadow: Boolean) {
        var xTmp = x
        for (textChar in string.toCharArray()) {
            val l = (System.currentTimeMillis() - (xTmp * 10 - y * 10)).toLong()
            val i: Int = Color.HSBtoRGB(l % 2000.0f.toInt() / 2000.0f, 0.8f, 0.8f)
            val tmp = textChar.toString()
            mc.fontRendererObj.drawString(tmp, xTmp, y, i, shadow)
            xTmp += mc.fontRendererObj.getCharWidth(textChar).toFloat()
        }
    }

    companion object {
        fun drawString(mcTextRenderer: MCTextRenderer, text: String?, x: Float, y: Float, size: Float, color: Color) {
            var x = x
            var y = y
            if (y % 0.5f == 0f) {
                y += 0.1f
            }
            val scale = size / 8
            GlStateManager.pushMatrix()
            val window = ScaledResolution(mcTextRenderer.mc)
            GlStateManager.scale(1.0 / window.scaleFactor, 1.0 / window.scaleFactor, 1.0)
            GlStateManager.scale(scale, scale, size)
            x /= scale
            y /= scale
            mcTextRenderer.mc.fontRendererObj.drawString(
                text,
                x.toInt() - mcTextRenderer.mc.fontRendererObj.getStringWidth(text) / 2,
                y.toInt() - mcTextRenderer.mc.fontRendererObj.FONT_HEIGHT / 2,
                color.getRGB()
            )
            GlStateManager.popMatrix()
            GlStateManager.color(1f, 1f, 1f, 1f)
        }
    }
}