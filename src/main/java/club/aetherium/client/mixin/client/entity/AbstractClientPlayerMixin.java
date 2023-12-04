package club.aetherium.client.mixin.client.entity;

import club.aetherium.client.AetheriumClient;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project aetherium.client
 */
@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerMixin {
    @Shadow protected abstract NetworkPlayerInfo getPlayerInfo();

    @Inject(method = "getLocationCape", at = @At("HEAD"), cancellable = true)
    public void getLocationCape(CallbackInfoReturnable<ResourceLocation> cir) {
        NetworkPlayerInfo networkPlayerInfo = this.getPlayerInfo();

        if (networkPlayerInfo != null) {
//            if(AetheriumClient.getInstance().getSocketClient().getUserCapeList().containsKey(networkPlayerInfo.getGameProfile().getName())) {
//                String cape = AetheriumClient.getInstance().getSocketClient().getUserCapeList().get(networkPlayerInfo.getGameProfile().getName());
//                cir.setReturnValue(new ResourceLocation("aetherium/capes/" + cape + ".png"));
//            }
        }
    }
}