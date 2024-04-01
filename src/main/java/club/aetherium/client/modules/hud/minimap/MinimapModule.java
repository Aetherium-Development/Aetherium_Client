package club.aetherium.client.modules.hud.minimap;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventRenderHud;
import club.aetherium.client.mixin.client.IMinecraftMixin;
import com.google.common.eventbus.Subscribe;
import club.aetherium.client.modules.hud.minimap.animation.MinimapAnimation;
import club.aetherium.client.modules.hud.minimap.interfaces.InterfaceHandler;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

import java.io.IOException;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Minimap", description = "Renders a smaller version of the world as a map on the HUD.")
public class MinimapModule extends Module {
    private XaeroMinimap minimap = new XaeroMinimap();
    private ScaledResolution res;

    private boolean loadedMinimap;

    @Override
    public void onEnable() {
        AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.WARNING, "Warning", "Enabling Minimap with Optifine Fast Render will not work. Disable Fast Render to use this mod."));
        if(!loadedMinimap) {
            loadedMinimap = true;

            try {
                minimap.load();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Subscribe
    public void onRender2D(EventRenderHud event) {
        res = new ScaledResolution(mc);

        mc.entityRenderer.setupOverlayRendering();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        InterfaceHandler.drawInterfaces(((IMinecraftMixin) mc).getTimer().renderPartialTicks);
        MinimapAnimation.tick();

        this.getBoundedRectangle().setW(75 * res.getScaleFactor());
        this.getBoundedRectangle().setH(75 * res.getScaleFactor());
    }
}
