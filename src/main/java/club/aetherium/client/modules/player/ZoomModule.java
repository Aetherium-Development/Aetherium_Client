package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.events.Tick;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Zoom", description = "Allows you to zoom", category = MetaCategory.PLAYER, hud = false)
public class ZoomModule extends Module {
    private KeybindSetting keybind;
    private boolean prevIsKeyDown = false;
    private float savedFOV = 0;

    private SimpleAnimation animation = new SimpleAnimation(0);

    @Override
    public void init() {
        keybind = new KeybindSetting("Zoom Key", Keyboard.KEY_C);
        addSetting(keybind);
        addSetting(new BooleanSetting("Smooth Zoom", false));
    }


    int scrollTotal = 4;

    private int getScrollAmount() {
        if (isEnabled()) {
            final int i = Mouse.getDWheel();

            if (i != 0)
            {
                if (i > 1)
                {
                    scrollTotal++;
                }

                if (i < -1)
                {
                    scrollTotal--;
                }
                if (scrollTotal > 16) {
                    scrollTotal = 16;
                }
                if (scrollTotal < 1) {
                    scrollTotal = 1;
                }
            }
        }
        return scrollTotal;
    }

    @Subscribe
    public void onTick(Tick tick) {
        if(!isEnabled()) return;

        boolean isKeyDown = keybind.isDown();

        if(prevIsKeyDown != isKeyDown) {
            if(isKeyDown) {
                savedFOV = Minecraft.getMinecraft().gameSettings.fovSetting;

                animation.setAnimation(30 + getScrollAmount(), 20);

                if(getBooleanSetting("Smooth Zoom").getValue()) {
                    Minecraft.getMinecraft().gameSettings.fovSetting = animation.getValue();
                } else {
                    Minecraft.getMinecraft().gameSettings.fovSetting = 30 + getScrollAmount();
                }

                Minecraft.getMinecraft().gameSettings.smoothCamera = true;
            } else {
                animation.setAnimation(savedFOV, 20);
                Minecraft.getMinecraft().gameSettings.fovSetting = savedFOV;
                Minecraft.getMinecraft().gameSettings.smoothCamera = false;
            }
        }
        prevIsKeyDown = isKeyDown;
    }
}