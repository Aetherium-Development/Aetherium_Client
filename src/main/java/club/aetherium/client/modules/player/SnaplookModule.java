package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.api.setting.config.ModeSetting;
import club.aetherium.client.events.EventTick;
import com.google.common.eventbus.Subscribe;
import org.lwjgl.input.Keyboard;

import java.util.ArrayList;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
@ModuleMetadata(name = "Snaplook", description = "Switch your perspective with a keybind", category = ModuleCategory.PLAYER, hud = false)
public class SnaplookModule extends Module {
    private boolean active;
    private int previous;

    public SnaplookModule() {
        addSetting(new KeybindSetting("Keybind", Keyboard.KEY_K));
        ArrayList<String> modes = new ArrayList<>();
        modes.add("Front");
        modes.add("Back");
        addSetting(new ModeSetting("Mode", "Front", modes));
    }

    @Subscribe
    public void onTick(EventTick event) {
        if(getKeybindSetting("Keybind").isDown()) {
            if(!active) {
                String type = this.getModeSetting("Mode").getValue();
                int perspective = 0;

                active = true;
                previous = mc.gameSettings.thirdPersonView;

                switch(type) {
                    case "Front":
                        perspective = 2;
                        break;
                    case "Back":
                        perspective = 1;
                        break;
                }

                mc.gameSettings.thirdPersonView = perspective;
                mc.renderGlobal.setDisplayListEntitiesDirty();
            }
        } else if(active) {
            active = false;
            mc.gameSettings.thirdPersonView = previous;
            mc.renderGlobal.setDisplayListEntitiesDirty();
        }
    }
}