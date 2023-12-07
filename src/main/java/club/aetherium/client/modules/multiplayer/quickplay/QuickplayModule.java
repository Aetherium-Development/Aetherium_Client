package club.aetherium.client.modules.multiplayer.quickplay;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.KeybindSetting;
import org.lwjgl.input.Keyboard;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Quickplay", description = "Quickly play a game on Hypixel.", category = ModuleCategory.MULTIPLAYER, hud = false)
public class QuickplayModule extends Module {
    private final QuickplayModule INSTANCE;
    private final KeybindSetting keybindSetting;


    public QuickplayModule() {
        super();
        keybindSetting = new KeybindSetting("Quickplay GUI Key", Keyboard.KEY_H);
        INSTANCE = this;
    }
}
