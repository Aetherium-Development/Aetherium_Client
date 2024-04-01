package club.aetherium.client.modules.general;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventTick;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(
        name = "Freelook",
        description = "Look around yourself without moving your player", category = ModuleCategory.PLAYER, hud = false)
public class FreelookModule extends Module {
    private boolean active;
    private float cameraYaw;
    private float cameraPitch;
    private int previousPerspective;
    private boolean perspectiveToggled;

    // apparently the warning notification on this module is broken and would show up during boot up on the client
    // it only happens on THIS specific fucking module, my brain cant comprehend this.
    // i have no fucking idea why it does that, so i fucking removed it lmao

    @Override
    public void init() {
        this.addSetting(new KeybindSetting("Freelook Key", Keyboard.KEY_F));
        this.addSetting(new BooleanSetting("Invert Y", true));
    }

    @Subscribe
    public void onTick(EventTick eventTick) {
        if(!this.isEnabled()) return;

        if(getKeybindSetting("Freelook Key").isDown() && mc.currentScreen == null) {
            perspectiveToggled = true;
            if(!active) {
                active = true;
                previousPerspective = Minecraft.getMinecraft().gameSettings.thirdPersonView;
                Minecraft.getMinecraft().gameSettings.thirdPersonView = 3;
                Entity renderView = Minecraft.getMinecraft().getRenderViewEntity();
                cameraYaw = renderView.rotationYaw;
                cameraPitch = renderView.rotationPitch;
            }
        }
        else {
            perspectiveToggled = false;
            if(active) {
                active = false;
                Minecraft.getMinecraft().gameSettings.thirdPersonView = previousPerspective;
                Minecraft.getMinecraft().renderGlobal.setDisplayListEntitiesDirty();
            }
        }
    }


    public float getCameraYaw() {
        return perspectiveToggled ? cameraYaw :
                Minecraft.getMinecraft().thePlayer != null ? Minecraft.getMinecraft().thePlayer.rotationYaw : 0;
    }

    public float getCameraPitch() {
        return perspectiveToggled ? cameraPitch :
                Minecraft.getMinecraft().thePlayer != null ? Minecraft.getMinecraft().thePlayer.rotationPitch : 0;
    }

    public boolean overrideMouse() {
        if (Minecraft.getMinecraft().inGameHasFocus && Display.isActive()) {
            if (!perspectiveToggled) {
                return true;
            }

            Minecraft.getMinecraft().mouseHelper.mouseXYChange();
            float f1 = Minecraft.getMinecraft().gameSettings.mouseSensitivity * 0.6F + 0.2F;
            float f2 = f1 * f1 * f1 * 8.0F;
            float f3 = (float) Minecraft.getMinecraft().mouseHelper.deltaX * f2;
            float f4 = (float) Minecraft.getMinecraft().mouseHelper.deltaY * f2;

            cameraYaw += f3 * 0.15F;

            if (getBooleanSetting("Invert Y").getValue()) {
                cameraPitch += f4 * 0.15F;
            } else {
                cameraPitch -= f4 * 0.15F;
            }

            if (cameraPitch > 90) cameraPitch = 90;
            if (cameraPitch < -90) cameraPitch = -90;
        }
        return false;
    }
}