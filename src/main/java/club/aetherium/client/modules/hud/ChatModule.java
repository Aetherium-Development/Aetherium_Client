package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ColorSetting;

import java.awt.*;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Chat", description = "Allows you to customize the chatbox.")
public class ChatModule extends Module {
    public ColorSetting color;
    public BooleanSetting shadow;

    public static ChatModule instance;

    @Override
    public void init() {
        color = new ColorSetting("Color", new Color(0, 0, 0, 120));
        color.setAlpha(120);
        this.shadow = new BooleanSetting("Shadow", true);
        ChatModule.instance = this;
        addSetting(color);
        addSetting(shadow);
    }
}