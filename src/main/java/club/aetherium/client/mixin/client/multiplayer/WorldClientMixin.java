package club.aetherium.client.mixin.client.multiplayer;

import net.minecraft.client.multiplayer.WorldClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * @author refactoring
 */

@Mixin(WorldClient.class)
public class WorldClientMixin {
    @ModifyConstant(method = "doVoidFogParticles", constant = @Constant(intValue = 1000))
    private int legacy$lowerTickCount(int original) {
        return 100;
    }
}
