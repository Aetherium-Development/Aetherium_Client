package club.aetherium.socket.packet.impl.clientbound;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class UserInfoPacket extends AetheriumPacket {

    private String mcUsername;

    public UserInfoPacket(String mcUsername) {
        super(PacketDirection.CLIENTBOUND);
        this.mcUsername = mcUsername;
    }

    public String getMcUsername() {
        return mcUsername;
    }

}
