package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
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

@ModuleMetadata(name = "Motion Blur", description = "Makes camera movement smooth", category = MetaCategory.PLAYER, hud = false)
public class MotionBlurModule extends Module {

    public static float value;

    @Override
    public void init() {
        addSetting(new FloatSetting("Blur Strength", 0.4F, 0.1F, 1F));
    }

    public void createAccumulation() {}
}