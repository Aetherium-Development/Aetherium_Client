package club.aetherium.client.mixin.client.renderer;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.mixin.client.IMinecraftMixin;
import club.aetherium.client.modules.player.OldAnimationsModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author thepython
 * @date 03-11-2023
 * @project Aetherium_Client
 */
@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @Shadow
    public ItemStack itemToRender;
    @Shadow
    public abstract void transformFirstPersonItem(float equipProgress, float swingProgress);
    @Shadow
    @Final
    public
    Minecraft mc;

    private boolean isEnabled() {
        return AetheriumClient.getInstance().getModuleManager().getModule(OldAnimationsModule.class).isEnabled();
    }

    @Inject(method = "performDrinking", at = @At("HEAD"), cancellable = true)
    public void oldDrinking(AbstractClientPlayer clientPlayer, float partialTicks, CallbackInfo callback) {
        if(isEnabled()) {
            callback.cancel();
            OldAnimationsModule.oldDrinking(itemToRender, clientPlayer, partialTicks);
        }
    }

    @Redirect(method = "renderItemInFirstPerson", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemRenderer;transformFirstPersonItem(FF)V"))
    public void allowUseAndSwing(ItemRenderer itemRenderer, float equipProgress, float swingProgress) {
        transformFirstPersonItem(equipProgress,
                swingProgress == 0.0F && isEnabled() ?
                        mc.thePlayer.getSwingProgress(((IMinecraftMixin)Minecraft.getMinecraft()).getTimer().renderPartialTicks) :
                        swingProgress);
    }

    @Inject(method = "doBlockTransformations", at = @At("RETURN"))
    public void oldBlocking(CallbackInfo callback) {
        if(isEnabled()) {
            OldAnimationsModule.oldBlocking();
        }
    }
}