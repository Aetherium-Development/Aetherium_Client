package club.aetherium.client.modules.multiplayer;

import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.client.ui.qp.QuickplayScreen;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.client.events.EventTick;
import com.google.common.eventbus.Subscribe;
import org.lwjgl.input.Keyboard;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project aetherium.client
 */
@ModuleMetadata(name = "Quickplay", description = "Quickly play a game on Hypixel.", category = ModuleCategory.MULTIPLAYER, hud = false)
public class QuickplayModule extends Module {
    @Override
    public void init() {
        addSetting(new KeybindSetting("Quickplay GUI", Keyboard.KEY_G));
    }

    @Subscribe
    public void onTick(EventTick eventTick) {
        if(getKeybindSetting("Quickplay GUI").isDown()) {
            if(mc.currentScreen == null) openQuickPlay();
        }
    }

    public void openQuickPlay() {
        mc.displayGuiScreen(new QuickplayScreen(null));
    }
}