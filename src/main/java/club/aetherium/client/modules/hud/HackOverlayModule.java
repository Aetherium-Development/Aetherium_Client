package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import de.labystudio.spotifyapi.open.Cache;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
@ModuleMetadata(name = "Hack Overlay", description = "Renders a fake Vape overlay.")
public class HackOverlayModule extends Module {
    @Subscribe
    public void onEvent(Render2D r2d) {
        if(!this.isEnabled())  return;
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/vapeoverlay.png"),
                5, 5, 162, 131, 0);
    }
}