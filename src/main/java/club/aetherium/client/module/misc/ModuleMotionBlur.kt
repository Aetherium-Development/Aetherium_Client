package club.aetherium.client.module.misc

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.setting.type.FloatSetting
import club.aetherium.client.core.Aetherium
import org.lwjgl.opengl.GL11

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "motionblur", category = IMetadata.Category.MISC)
class ModuleMotionBlur : AbstractModule() {
    var mBlurMultiplier: FloatSetting

    init {
        mBlurMultiplier = FloatSetting(5.0f, 0.0f, 10.0f, "multiplier")
    }

    companion object {
        var f = 0f
        @JvmStatic
        fun createAccumulation() {
            val f = accumulationValue
            GL11.glAccum(GL11.GL_MULT, f)
            GL11.glAccum(GL11.GL_ACCUM, 1.0f - f)
            GL11.glAccum(GL11.GL_RETURN, 1.0f)
        }

        val multiplier: Float
            get() = Aetherium.moduleManager.getModule(ModuleMotionBlur::class.java)!!.mBlurMultiplier.value?.times(10)!!
        val accumulationValue: Float
            get() {
                f = multiplier * 12.0f
                val lastTimestampInGame = System.currentTimeMillis()
                if (f > 996.0f) {
                    f = 996.0f
                }
                if (f > 990.0f) {
                    f = 990.0f
                }
                val i = System.currentTimeMillis() - lastTimestampInGame
                return if (i > 10000L) {
                    0.0f
                } else {
                    if (f < 0.0f) {
                        f = 0.0f
                    }
                    f / 1000.0f
                }
            }
    }
}