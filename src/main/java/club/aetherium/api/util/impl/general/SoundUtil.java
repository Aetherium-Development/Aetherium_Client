package club.aetherium.api.util.impl.general;

import club.aetherium.api.util.Utility;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
public class SoundUtil implements Utility {
    public static synchronized void ring() {
        new Thread(() -> {
            try
            {
                Clip clip = AudioSystem.getClip();
                AudioInputStream inputStream = AudioSystem.getAudioInputStream(Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation("aetherium/sounds/mention.wav")).getInputStream());
                clip.open(inputStream);
                clip.start();
            } catch (Exception e)
            {
                e.printStackTrace();
            }
        }).start();
    }
}