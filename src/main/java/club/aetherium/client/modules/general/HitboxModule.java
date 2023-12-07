package club.aetherium.client.modules.general;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Hitbox", description = "Render a box around entities", category = ModuleCategory.GENERAL, hud = false)
public class HitboxModule extends Module {
    @Override
    public void onEnable() {
        if(mc.getRenderManager() != null) {
            mc.getRenderManager().setDebugBoundingBox(true);
        }
    }

    @Override
    public void onDisable() {
        if(mc.getRenderManager() != null) {
            mc.getRenderManager().setDebugBoundingBox(false);
        }
    }
}