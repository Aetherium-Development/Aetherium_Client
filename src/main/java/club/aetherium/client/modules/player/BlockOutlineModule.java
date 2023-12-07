package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.setting.config.FloatSetting;

import java.awt.*;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "Block Outline", description = "Shows outline around blocks", hud = false, category = ModuleCategory.PLAYER)
public class BlockOutlineModule extends Module {
    public BlockOutlineModule() {
        addSetting(new BooleanSetting("Outline", false));
        addSetting(new BooleanSetting("Fill", false));
        addSetting(new ColorSetting("Outline Color", Color.RED));
        addSetting(new ColorSetting("Fill Color", Color.RED));
        addSetting(new FloatSetting("Width", 3F, 1, 10));
        addSetting(new FloatSetting("Opacity", 0.5F, 0.1F, 1F));
    }
}