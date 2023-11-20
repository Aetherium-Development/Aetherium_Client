package club.aetherium.socket.packet.impl.servertoclient;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class LoginResultPacket extends AetheriumPacket {

    private boolean success;

    public LoginResultPacket(boolean success) {
        super(PacketDirection.SERVER_TO_CLIENT);
        this.success = success;
    }

    public boolean isSuccess() {
        return success;
    }

}
