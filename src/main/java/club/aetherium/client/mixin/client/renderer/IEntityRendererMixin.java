package club.aetherium.client.mixin.client.renderer;

import net.minecraft.client.renderer.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */

@Mixin(EntityRenderer.class)
public interface IEntityRendererMixin {
    @Accessor
    void setCloudFog(boolean isFog);
}