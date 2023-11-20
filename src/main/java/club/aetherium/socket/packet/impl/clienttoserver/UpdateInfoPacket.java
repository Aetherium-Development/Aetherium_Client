package club.aetherium.socket.packet.impl.clienttoserver;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class UpdateInfoPacket extends AetheriumPacket {

    private String username;

    public UpdateInfoPacket(String username) {
        super(PacketDirection.CLIENT_TO_SERVER);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

}
