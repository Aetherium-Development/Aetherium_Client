package club.aetherium.client.modules.player;

import club.aetherium.client.events.EventPlayer;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.events.EventMC;
import club.aetherium.client.events.EventTick;
import com.google.common.eventbus.Subscribe;
import org.lwjgl.input.Keyboard;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Zoom", description = "Allows you to zoom", category = ModuleCategory.PLAYER, hud = false)
public class ZoomModule extends Module {
    private KeybindSetting keybind;
    private SimpleAnimation zoomAnimation = new SimpleAnimation(0.0F);
    private boolean active;
    private float lastSensitivity;
    private float currentFactor = 1;
    public boolean wasCinematic;

    @Override
    public void init() {
        keybind = new KeybindSetting("Zoom Key", Keyboard.KEY_C);
        addSetting(keybind);
        addSetting(new BooleanSetting("Smooth Zoom", false));
        addSetting(new BooleanSetting("Scroll Zoom", false));
        addSetting(new BooleanSetting("Cinematic Camera", false));
        addSetting(new FloatSetting("Zoom Factor", 4f, 2f, 15f));
    }



    @Subscribe
    public void onTick(EventTick eventTick) {
        if(!isEnabled()) return;

        boolean isKeyDown = keybind.isDown();

        if(isKeyDown) {
            if(!active) {
                active = true;
                lastSensitivity = mc.gameSettings.mouseSensitivity;
                resetFactor();
                wasCinematic = this.mc.gameSettings.smoothCamera;
                mc.gameSettings.smoothCamera = getBooleanSetting("Cinematic Camera").getValue();
                mc.renderGlobal.setDisplayListEntitiesDirty();
            }
        } else if(active) {
            active = false;
            setFactor(1);
            mc.gameSettings.mouseSensitivity = lastSensitivity;
            mc.gameSettings.smoothCamera = wasCinematic;
        }
    }

    @Subscribe
    public void onFovChange(EventPlayer.FOVChange fovChange) {
        if(!isEnabled()) return;
        zoomAnimation.setAnimation(currentFactor, 20);
        fovChange.setFov(fovChange.getFov() * (this.getBooleanSetting("Smooth Zoom").getValue() ? zoomAnimation.getValue() : currentFactor));
    }

    @Subscribe
    public void onScroll(EventMC.Scroll evt) {
        if(active && this.getBooleanSetting("Scroll Zoom").getValue()) {
            evt.setCanceled(true);
            if(evt.getAmount() < 0) {
                if(currentFactor < 0.98) {
                    currentFactor += 0.05F;
                }
            } else if(evt.getAmount() > 0) {
                if(currentFactor > 0.06) {
                    currentFactor -= 0.05F;
                }
            }
        }
    }

    public void resetFactor() {
        setFactor(1 / getFloatSetting("Zoom Factor").getValue());
    }

    public void setFactor(float factor) {
        if(factor != currentFactor) {
            mc.renderGlobal.setDisplayListEntitiesDirty();
        }
        currentFactor = factor;
    }
}