package club.aetherium.client.modules.general;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.util.impl.render.DisplayUtil;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project aetherium.client
 */
@ModuleMetadata(name = "Borderless Fullscreen", description = "Removes the borders from a fullscreen window", category = MetaCategory.GENERAL, hud = false)
public class WindowedFullscreenModule extends Module {
    private boolean wasFullScreen = false;

    @Override
    public void onEnable() {
//        this.wasFullScreen = mc.isFullScreen();
//
//        if (this.wasFullScreen) {
//            mc.toggleFullscreen();
//        }
//
//        DisplayUtil.toggleBorderlessFS();
    }

    @Override
    public void onDisable() {
//        DisplayUtil.toggleBorderlessFS();
//
//        if (this.wasFullScreen) {
//            this.mc.toggleFullscreen();
//        }
    }
}