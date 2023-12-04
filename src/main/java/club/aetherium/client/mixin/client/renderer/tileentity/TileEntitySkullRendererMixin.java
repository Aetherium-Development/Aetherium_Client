package club.aetherium.client.mixin.client.renderer.tileentity;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */

import club.aetherium.client.AetheriumClient;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;

@Mixin(TileEntitySkullRenderer.class)
public class TileEntitySkullRendererMixin {

    @Inject(method = "renderSkull", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/ModelBase;render(Lnet/minecraft/entity/Entity;FFFFFF)V"))
    private void enableBlending(CallbackInfo ci) {
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
    }

    @Inject(method = "renderTileEntityAt(Lnet/minecraft/tileentity/TileEntitySkull;DDDFI)V", at = @At("HEAD"), cancellable = true)
    private void disableSkulls(CallbackInfo ci) {
        if (AetheriumClient.getInstance().getSettings().getBooleanSetting("Disable Skulls").getValue()) {
            ci.cancel();
        }
    }
}