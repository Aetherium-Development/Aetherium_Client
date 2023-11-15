package club.aetherium.client.module.misc;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.api.setting.type.FloatSetting;
import club.aetherium.client.core.Aetherium;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "motionblur", category = IMetadata.Category.MISC)
public class ModuleMotionBlur extends AbstractModule {
    public FloatSetting mBlurMultiplier;
    
    public static float f;      

    public ModuleMotionBlur() {
        super();
        mBlurMultiplier = new FloatSetting(5.0F, 0.0F, 10.0F, "multiplier");
    }

    public static void createAccumulation() {
        float f = getAccumulationValue();
        GL11.glAccum(GL11.GL_MULT, f);
        GL11.glAccum(GL11.GL_ACCUM, 1.0F - f);
        GL11.glAccum(GL11.GL_RETURN, 1.0F);
    }

    public static float getMultiplier() {
        return Aetherium.moduleManager.getModule(ModuleMotionBlur.class).mBlurMultiplier.getValue() * 10;
    }

    public static float getAccumulationValue() {
        f = getMultiplier() * 12.0F;
        long lastTimestampInGame = System.currentTimeMillis();

        if (f > 996.0F) {
            f = 996.0F;
        }

        if (f > 990.0F) {
            f = 990.0F;
        }

        long i = System.currentTimeMillis() - lastTimestampInGame;

        if (i > 10000L) {
            return 0.0F;
        } else {
            if (f < 0.0F) {
                f = 0.0F;
            }

            return f / 1000.0F;
        }
    }
}