package club.aetherium.client.mixin.client.network;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventPlayer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@Mixin(NetHandlerPlayClient.class)
public class NetHandlerPlayClientMixin {
    @Shadow
    private WorldClient clientWorldController;

    @Inject(method = "handleEntityStatus", at = @At("RETURN"))
    public void handleEntityStatus$RETURN(S19PacketEntityStatus packetIn, CallbackInfo callback) {
        if(packetIn.getOpCode() == 2) {
            AetheriumClient.getInstance().getEventManager().post(new EventPlayer.Damage(packetIn.getEntity(clientWorldController)));
        }
    }
}