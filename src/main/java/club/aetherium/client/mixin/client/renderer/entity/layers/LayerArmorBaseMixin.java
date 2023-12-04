package club.aetherium.client.mixin.client.renderer.entity.layers;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.OldAnimationsModule;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */


@Mixin(LayerArmorBase.class)
public class LayerArmorBaseMixin {

    private boolean isEnabled() {
        return AetheriumClient.getInstance().getModuleManager().getModule(OldAnimationsModule.class).isEnabled();
    }


    @Inject(method = "shouldCombineTextures", at = @At("HEAD"), cancellable = true)
    public void oldArmour(CallbackInfoReturnable<Boolean> callback) {
        if(isEnabled()) {
            callback.setReturnValue(true);
        }
    }

}