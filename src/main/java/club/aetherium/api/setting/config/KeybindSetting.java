package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;
import club.aetherium.client.events.MinecraftEvent;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@Getter @Setter
public class KeybindSetting extends Setting<Integer> {
    private boolean binding = false;

    public KeybindSetting(String name, Integer value) {
        super(name, value);
        setHeight(35);
    }

    public boolean isDown() {
        return Keyboard.isKeyDown(getValue()) && Minecraft.getMinecraft().currentScreen == null;
    }
}