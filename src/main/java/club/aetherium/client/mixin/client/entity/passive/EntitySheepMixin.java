package club.aetherium.client.mixin.client.entity.passive;

import club.aetherium.api.util.impl.general.DyeBlending;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.item.EnumDyeColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author refactoring
 */
@Mixin(EntitySheep.class)
public class EntitySheepMixin {

    @Inject(method = "getDyeColorMixFromParents", at = @At("HEAD"), cancellable = true)
    private void legacy$getChildColor(EntityAnimal father, EntityAnimal mother,
                                      CallbackInfoReturnable<EnumDyeColor> cir) {

        if (father instanceof EntitySheep
                && mother instanceof EntitySheep) {
            final EnumDyeColor fatherColor = ((EntitySheep) father).getFleeceColor();
            final EnumDyeColor motherColor = ((EntitySheep) mother).getFleeceColor();

            final EnumDyeColor blended = DyeBlending.getBlendedColor(fatherColor, motherColor);

            if (blended != null) {
                cir.setReturnValue(blended);
            } else {
                cir.setReturnValue(father.worldObj.rand.nextBoolean() ? fatherColor : motherColor);
            }
        }
    }
}
