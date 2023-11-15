package club.aetherium.mixin.client.network;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.EventDamage;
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
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Mixin(NetHandlerPlayClient.class)
public class MixinNetHandlerPlayClient {
    @Shadow
    private WorldClient clientWorldController;

    @Inject(method = "handleEntityStatus", at = @At("RETURN"))
    public void aetherium$handleEntityStatus$RETURN(S19PacketEntityStatus packetIn, CallbackInfo callback) {
        if(packetIn.getOpCode() == 2) {
            Aetherium.INSTANCE.getBus().publish(new EventDamage(packetIn.getEntity(clientWorldController)));
        }
    }
}