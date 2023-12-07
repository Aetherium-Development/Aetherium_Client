package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.util.culling.EntityCullingModBase;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Entity Culling", description = "Cull entities", category = ModuleCategory.PLAYER, hud = false)
public class EntityCullingModule extends Module {
    @Override
    public void init() {
        super.init();
        addSetting(new FloatSetting("Tracing Distance", 128F, 32F, 512F));
        addSetting(new FloatSetting("Delay", 10F, 1F, 100F));
        addSetting(new FloatSetting("Hitbox Limit", 10F, 1F, 100F));
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        EntityCullingModBase.enabled = enabled;
    }
}