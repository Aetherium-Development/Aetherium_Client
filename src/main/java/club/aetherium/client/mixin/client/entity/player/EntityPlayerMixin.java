package club.aetherium.client.mixin.client.entity.player;

import club.aetherium.client.events.EventPlayer;
import club.aetherium.client.AetheriumClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@Mixin(EntityPlayer.class)
public class EntityPlayerMixin {

    private EventPlayer.Attack attack;

    @Inject(method = "attackTargetEntityWithCurrentItem", at = @At("HEAD"))
    public void attackTargetEntityWithCurrentItem$HEAD(Entity targetEntity, CallbackInfo ci) {
        if (targetEntity.canAttackWithItem()) {
            attack = new EventPlayer.Attack(targetEntity);
            AetheriumClient.getInstance().getEventManager().post(attack);
        }
    }
}