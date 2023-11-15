package club.aetherium.mixin.entity.player;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.EventAttack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Mixin(EntityPlayer.class)
public class MixinEntityPlayer {
    @Inject(method = "attackTargetEntityWithCurrentItem", at = @At("HEAD"))
    public void aetherium$attackTargetEntityWithCurrentItem$HEAD(Entity targetEntity, CallbackInfo ci) {
        if (targetEntity.canAttackWithItem()) {
            Aetherium.INSTANCE.getBus().publish(new EventAttack(targetEntity));
        }
    }
}