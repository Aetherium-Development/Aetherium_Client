package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "W.A.I.L.A.", description = "What am I looking at?")
public class WAILAModule extends Module {
    @Subscribe
    public void render2D(Render2D event) {
        
    }
}