package club.aetherium.client.mixin.client.renderer.entity;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(RenderPlayer.class)
public abstract class RenderPlayerMixin extends Render<AbstractClientPlayer> {

    protected RenderPlayerMixin(RenderManager renderManager) {
        super(renderManager);
    }
}