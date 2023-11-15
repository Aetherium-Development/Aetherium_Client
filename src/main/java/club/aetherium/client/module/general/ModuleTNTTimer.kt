package club.aetherium.client.module.general

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import net.minecraft.client.renderer.GlStateManager
import net.minecraft.client.renderer.Tessellator
import net.minecraft.client.renderer.entity.RenderTNTPrimed
import net.minecraft.client.renderer.vertex.DefaultVertexFormats
import net.minecraft.entity.item.EntityTNTPrimed
import org.lwjgl.opengl.GL11
import java.awt.Color
import java.text.DecimalFormat
import kotlin.math.min

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "tnttimer", category = IMetadata.Category.GENERAL)
class ModuleTNTTimer : AbstractModule() {
    private var playingBedwars = false
    private var timeFormatter: DecimalFormat? = DecimalFormat("0.00")
    fun tick() {
        if (timeFormatter == null) {
            timeFormatter = DecimalFormat("0.00")
        }
        if (mc.currentServerData == null ||
            mc.currentServerData.serverIP == null
        ) {
            return
        }
        playingBedwars = if (!mc.isSingleplayer) {
            mc.currentServerData.serverIP.contains("hypixel.net")
        } else {
            false
        }
    }

    fun renderTag(
        tntRenderer: RenderTNTPrimed,
        tntPrimed: EntityTNTPrimed,
        x: Double,
        y: Double,
        z: Double,
        partialTicks: Float
    ) {
        if (!state()) {
            return
        }

        // hypixel changes the fuse time in bedwars to explode around the 28th tick,
        // which makes the value of the fuse starting timer presumably 52 instead of 80
        // this can fluctuate between 27 and 28, but 28 seems to be more common, so we can sit with that instead
        val fuseTimer = if (playingBedwars) tntPrimed.fuse - 28 else tntPrimed.fuse
        if (fuseTimer < 1) return
        val distance = tntPrimed.getDistanceSqToEntity(tntRenderer.renderManager.livingPlayer)
        if (distance <= 4096.0) {
            val number = (fuseTimer - partialTicks) / 20f
            val time = timeFormatter!!.format(number.toDouble())
            val fontrenderer = tntRenderer.fontRendererFromRenderManager
            GlStateManager.pushMatrix()
            GlStateManager.translate(x.toFloat() + 0.0f, y.toFloat() + tntPrimed.height + 0.5f, z.toFloat())
            GL11.glNormal3f(0.0f, 1.0f, 0.0f)
            GlStateManager.rotate(-tntRenderer.renderManager.playerViewY, 0.0f, 1.0f, 0.0f)
            var xMultiplier = 1 // Nametag x rotations should flip in front-facing 3rd person
            if (mc.gameSettings.thirdPersonView == 2) {
                xMultiplier = -1
            }
            val scale = 0.02666667f
            GlStateManager.rotate(tntRenderer.renderManager.playerViewX * xMultiplier, 1.0f, 0.0f, 0.0f)
            GlStateManager.scale(-scale, -scale, scale)
            GlStateManager.disableLighting()
            GlStateManager.depthMask(false)
            GlStateManager.disableDepth()
            GlStateManager.enableBlend()
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0)
            val tessellator = Tessellator.getInstance()
            val worldrenderer = tessellator.worldRenderer
            val stringWidth = fontrenderer.getStringWidth(time) shr 1
            val green = min((fuseTimer / if (playingBedwars) 52 else 80f).toDouble(), 1.0)
                .toFloat()
            val color = Color(1f - green, green, 0f)
            GlStateManager.enableDepth()
            GlStateManager.depthMask(true)
            GlStateManager.disableTexture2D()
            worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR)
            worldrenderer.pos((-stringWidth - 1).toDouble(), -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex()
            worldrenderer.pos((-stringWidth - 1).toDouble(), 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex()
            worldrenderer.pos((stringWidth + 1).toDouble(), 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex()
            worldrenderer.pos((stringWidth + 1).toDouble(), -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).endVertex()
            tessellator.draw()
            GlStateManager.enableTexture2D()
            fontrenderer.drawString(time, -fontrenderer.getStringWidth(time) shr 1, 0, color.rgb)
            GlStateManager.enableLighting()
            GlStateManager.disableBlend()
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f)
            GlStateManager.popMatrix()
        }
    }
}

private operator fun Int.div(number: Number): Number {
    return this.toFloat() / number.toFloat()
}
