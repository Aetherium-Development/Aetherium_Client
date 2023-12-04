package club.aetherium.client.mixin.client.renderer;

import club.aetherium.client.AetheriumClient;
import net.minecraft.client.renderer.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * @author refactoring
 */
@Mixin(EntityRenderer.class)
public class EntityRendererMixin_ParallaxFix {
    @ModifyConstant(method = "orientCamera", constant = @Constant(floatValue = -0.1F))
    private float aetherium$modifyParallax(float original) {
        return AetheriumClient.getInstance().getSettings().getBooleanSetting("Parallax Fix").getValue() ? 0.05F : original;
    }
}
