package club.aetherium.mixin.client.renderer.entity;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.module.general.ModuleTNTTimer;
import net.minecraft.client.renderer.entity.RenderTNTPrimed;
import net.minecraft.entity.item.EntityTNTPrimed;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@Mixin(RenderTNTPrimed.class)
public class MixinRenderTNTPrimed {
    @Inject(method = "doRender(Lnet/minecraft/entity/item/EntityTNTPrimed;DDDFF)V", at = @At("HEAD"))
    private void doRender(EntityTNTPrimed entity, double x, double y, double z, float entityYaw, float partialTicks, CallbackInfo ci) {
        Aetherium.moduleManager.getModule(ModuleTNTTimer.class).renderTag((RenderTNTPrimed) ((Object)this), entity, x, y, z, partialTicks);
    }
}