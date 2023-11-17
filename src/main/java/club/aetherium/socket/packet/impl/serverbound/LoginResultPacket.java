package club.aetherium.socket.packet.impl.serverbound;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class LoginResultPacket extends AetheriumPacket {

    private boolean success;

    public LoginResultPacket(boolean success) {
        super(PacketDirection.SERVERBOUND);
        this.success = success;
    }

    public boolean isSuccess() {
        return success;
    }

}
