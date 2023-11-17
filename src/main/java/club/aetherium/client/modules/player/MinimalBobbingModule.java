package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Minimal Bobbing", description = "Reduces your bobbing.", category = MetaCategory.PLAYER, hud = false)
public class MinimalBobbingModule extends Module { }