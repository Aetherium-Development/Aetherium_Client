package club.aetherium.utils

import net.minecraft.client.Minecraft
import net.minecraft.util.ResourceLocation
import java.io.BufferedInputStream
import javax.sound.sampled.AudioSystem

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
object SoundUtil {
    @JvmStatic
    @Synchronized
    fun ring() {
        Thread {
            try {
                val clip = AudioSystem.getClip()
                val inputStream = AudioSystem.getAudioInputStream(
                    BufferedInputStream(
                    Minecraft.getMinecraft().resourceManager.getResource(
                        ResourceLocation(
                            "aetherium",
                            "sounds/mention.wav"
                        )
                    ).inputStream
                    )
                )
                clip.open(inputStream)
                clip.start()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
}