package club.aetherium.client.mixin.client.entity.item;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.TNTTimerModule;
import net.minecraft.client.renderer.entity.RenderTNTPrimed;
import net.minecraft.entity.item.EntityTNTPrimed;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@Mixin(RenderTNTPrimed.class)
public class RenderTNTPrimedMixin {
    @Inject(method = "doRender(Lnet/minecraft/entity/item/EntityTNTPrimed;DDDFF)V", at = @At("HEAD"))
    private void doRender(EntityTNTPrimed entity, double x, double y, double z, float entityYaw, float partialTicks, CallbackInfo ci) {
        AetheriumClient.getInstance().getModuleManager().getModule(TNTTimerModule.class).renderTag((RenderTNTPrimed) ((Object)this), entity, x, y, z, partialTicks);
    }
}