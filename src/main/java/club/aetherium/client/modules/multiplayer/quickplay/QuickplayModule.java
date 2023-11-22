package club.aetherium.client.modules.multiplayer.quickplay;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.api.util.impl.general.KeyBindingRegistry;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Quickplay", description = "Quickly play a game on Hypixel.", category = MetaCategory.MULTIPLAYER, hud = false)
public class QuickplayModule extends Module {
    private final QuickplayModule INSTANCE;
    private final KeybindSetting keybindSetting;


    public QuickplayModule() {
        super();
        keybindSetting = new KeybindSetting("Quickplay GUI Key", Keyboard.KEY_H);
        INSTANCE = this;
    }
}
