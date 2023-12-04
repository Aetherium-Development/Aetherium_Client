package club.aetherium.client.mixin.client.particle;

import net.minecraft.client.particle.EntityFX;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * @author refactoring
 */
@Mixin(EntityFX.class)
public class EntityFXMixin {
    @Redirect(method = "renderParticle", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/EntityFX;getBrightnessForRender(F)I"))
    private int legacy$staticParticleColor(EntityFX particle, float partialTicks) {
        return 15728880;
    }
}
