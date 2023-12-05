package club.aetherium.client.mixin.client.renderer.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * @author refactoring
 */
@Mixin(Render.class)
public interface IRenderMixin {
    @Invoker("getEntityTexture")
    public ResourceLocation _getEntityTexture(Entity e);
}
