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
@ModuleMetadata(name = "ToggleSneak", description = "Allows you to keep sneaking without holding the sneak key", hud = false)
public class ToggleSneakModule extends Module {

    private final KeyBinding sneakKey = Minecraft.getMinecraft().gameSettings.keyBindSneak;
    private boolean toggled = false;
    private boolean wasPressed = false;
    private String renderString = "";

    @Subscribe
    public void onTickModule(EventTick eventTick) {
        if(!this.isEnabled()) return;
        {
            if (toggled) {
                KeyBinding.setKeyBindState(sneakKey.getKeyCode(), true);
            }
            if (Keyboard.isKeyDown(sneakKey.getKeyCode()) && !wasPressed) {
                toggled = !toggled;
                wasPressed = true;
                KeyBinding.setKeyBindState(sneakKey.getKeyCode(), true);
            }
            if (!Keyboard.isKeyDown(sneakKey.getKeyCode()) && wasPressed) {
                wasPressed = false;
            }
        }
    }

    @Override
    public String getText() {
        if (toggled) {
            renderString = "[Sneaking (Toggled)]";
            KeyBinding.setKeyBindState(sneakKey.getKeyCode(), true);
        }
        if (!toggled && !sneakKey.isPressed()) {
            renderString = "0";
        }
        if (Keyboard.isKeyDown(sneakKey.getKeyCode()) && !wasPressed) {
            toggled = !toggled;
            wasPressed = true;
            KeyBinding.setKeyBindState(sneakKey.getKeyCode(), true);
        }
        if (!Keyboard.isKeyDown(sneakKey.getKeyCode()) && wasPressed) {
            wasPressed = false;
        }
        return renderString;
    }
}