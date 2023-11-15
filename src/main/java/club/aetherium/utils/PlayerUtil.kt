package club.aetherium.utils

import net.minecraft.client.Minecraft
import net.minecraft.util.MathHelper

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
class PlayerUtil {

    companion object {
        val mc = Minecraft.getMinecraft()

        val speed: Float
            /**
             * Calculate the player's speed.
             */
            get() {
                val distTraveledLastTickX: Double = mc.thePlayer.posX - mc.thePlayer.prevPosX
                val distTraveledLastTickZ: Double = mc.thePlayer.posZ - mc.thePlayer.prevPosZ
                val currentSpeed = MathHelper.sqrt_double(
                    distTraveledLastTickX * distTraveledLastTickX
                            + distTraveledLastTickZ * distTraveledLastTickZ
                ).toDouble()
                return (currentSpeed / 0.05).toFloat()
            }
    }
}