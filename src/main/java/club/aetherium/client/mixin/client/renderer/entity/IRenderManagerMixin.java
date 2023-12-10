package club.aetherium.client.mixin.client.renderer.entity;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * @author refactoring
 */
@Mixin(RenderManager.class)
public interface IRenderManagerMixin {
    @Accessor("playerRenderer")
    public RenderPlayer getPlayerRenderer();
}
