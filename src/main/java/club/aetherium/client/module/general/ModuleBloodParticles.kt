package club.aetherium.client.module.general

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.setting.type.BooleanSetting
import club.aetherium.api.setting.type.FloatSetting
import club.aetherium.client.event.EventAttack
import io.github.nevalackin.radbus.Listen
import net.minecraft.block.Block
import net.minecraft.init.Blocks
import net.minecraft.util.EnumParticleTypes

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "bloodparticles", category = IMetadata.Category.GENERAL)
class ModuleBloodParticles : AbstractModule() {
    private val enabled: BooleanSetting?
    private val multiplier: FloatSetting?

    init {
        enabled = addSetting(BooleanSetting(true, "renderparticles"))
        multiplier = addSetting(FloatSetting(5.0f, 1.0f, 20.0f, "multiplier"))
    }

    @Listen
    fun onAttack(event: EventAttack) {
        if (!state()) return
        if (enabled?.value?.equals(true) == true) {
            for (i in 0 until(settings["Multiplier"] as FloatSetting).value) {
                mc.theWorld.spawnParticle(
                    EnumParticleTypes.BLOCK_CRACK,
                    event.target.posX,
                    event.target.posY + event.target.height - 0.75,
                    event.target.posZ,
                    0.0,
                    0.0,
                    0.0,
                    Block.getStateId(Blocks.redstone_block.defaultState)
                )
            }
        }
    }
}

private infix fun Number.until(value: Float?): IntRange {
    return this.toInt() until value!!.toInt()
}
