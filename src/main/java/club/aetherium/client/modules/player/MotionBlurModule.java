package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.setting.config.ModeSetting;
import club.aetherium.client.AetheriumClient;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;

/**
 * Motion Blur Module
 *
 * @author zslddd
 * @date 02-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Motion Blur", description = "Makes camera movement smooth", category = ModuleCategory.PLAYER, hud = false)
public class MotionBlurModule extends Module {
    public static float f;

    @Override
    public void init() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Shader");
        arrayList.add("Accumulation");
        addSetting(new ModeSetting("Blur Mode", "Accumulation", arrayList));
        addSetting(new FloatSetting("Blur Strength", 0.4F, 0.1F, 1F));
    }

    @Override
    public void onEnable() {
        if(AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class).getModeSetting("Blur Mode").getValue().equals("Shader")){
            AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.WARNING, "Warning", "Shader Motion Blur will not work if Optifine Fast Render is enabled. Switch to Accumulation if you want to keep Fast Render on."));
        }
    }

    public void createAccumulation() {
        if(AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class).isEnabled() && getModeSetting("Blur Mode").getValue().equals("Accumulation")) {
            float accumulationMultiplier = getAccumulationMultiplier();

            GL11.glAccum(GL11.GL_MULT, accumulationMultiplier);
            GL11.glAccum(GL11.GL_ACCUM, 1.0F - accumulationMultiplier);
            GL11.glAccum(GL11.GL_RETURN, 1.0F);
        }
    }

    public static float getAccumulationMultiplier() {
        float multiplier = getMotionBlurMultiplier() * 10.0F;

        multiplier = Math.max(0.0F, Math.min(996.0F, multiplier));

        long lastTimestampInGame = System.currentTimeMillis();
        long elapsedTime = System.currentTimeMillis() - lastTimestampInGame;

        if (elapsedTime > 10000L) {
            return 0.0F;
        } else {
            multiplier = Math.max(0.0F, multiplier);
            return multiplier / 1000.0F;
        }
    }

    private static float getMotionBlurMultiplier() {
        MotionBlurModule motionBlurModule = AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class);
        float blurStrength = motionBlurModule.getFloatSetting("Blur Strength").getValue();

        return blurStrength * 100;
    }
}