package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.FloatSetting;
import org.lwjgl.opengl.GL11;

/**
 * Motion Blur Module
 *
 * @author zslddd
 * @date 02-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Motion Blur", description = "Makes camera movement smooth")
public class MotionBlurModule extends Module {

    public static float value;

    @Override
    public void init() {
        addSetting(new FloatSetting("Blur Strength", 1F, 1, 10));
    }

    public void createAccumulation() {
        if (this.isEnabled()) {
            float value = getAccumulationValue();
            System.out.println(value);
            GL11.glAccum(GL11.GL_MULT, value);
            GL11.glAccum(GL11.GL_ACCUM, 1.0F - value);
            GL11.glAccum(GL11.GL_RETURN, 1.0F);
        }
    }

    public float getMultiplier() {
        return getFloatSetting("Blur Strength").getValue() * 10;
    }

    public float getAccumulationValue() {
        value = getMultiplier() * 12.0F;
        long lastTimestampInGame = System.currentTimeMillis();

        if (value > 996.0F) {
            value = 996.0F;
        }

        if (value > 990.0F) {
            value = 990.0F;
        }

        long i = System.currentTimeMillis() - lastTimestampInGame;

        if (i > 10000L) {
            return 0.0F;
        } else {
            if (value < 0.0F) {
                value = 0.0F;
            }

            return value;
        }
    }
}