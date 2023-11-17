package club.aetherium.api.util.impl.general;

import club.aetherium.api.util.Utility;
import net.legacyfabric.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
import net.minecraft.client.settings.KeyBinding;
import org.apache.commons.lang3.ArrayUtils;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class KeyBindingRegistry implements Utility {
    public static void register(KeyBinding key) {
        KeyBindingRegistryImpl.registerKeyBinding(key);
    }
}