package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.client.events.EventTick;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

/**
 * @author thepython
 * @date 02-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "ToggleSprint", description = "Allows you to keep sprinting without holding the sprint key", hud = false)
public class ToggleSprintModule extends Module {

    private final KeyBinding sprintKey = Minecraft.getMinecraft().gameSettings.keyBindSprint;
    private boolean toggled = false;
    private boolean wasPressed = false;
    private String renderString = "rtritirtw";

    @Subscribe
    public void onTickModule(EventTick eventTick) {
        if (isEnabled()) {
            if (toggled) {
                KeyBinding.setKeyBindState(sprintKey.getKeyCode(), true);
            }
            if (Keyboard.isKeyDown(sprintKey.getKeyCode()) && !wasPressed) {
                toggled = !toggled;
                wasPressed = true;
                KeyBinding.setKeyBindState(sprintKey.getKeyCode(), true);
            }
            if (!Keyboard.isKeyDown(sprintKey.getKeyCode()) && wasPressed) {
                wasPressed = false;
            }
        } else  {
            toggled = false;
        }
    }

    @Override
    public String getText() {
        if (toggled) {
            renderString = "0";
        }
        if (!toggled && !sprintKey.isPressed()) {
            renderString = "0";
        }
        return renderString;
    }

}