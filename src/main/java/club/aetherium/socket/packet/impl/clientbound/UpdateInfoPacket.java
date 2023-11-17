package club.aetherium.socket.packet.impl.clientbound;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class UpdateInfoPacket extends AetheriumPacket {

    private String username;

    public UpdateInfoPacket(String username) {
        super(PacketDirection.CLIENTBOUND);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

}
