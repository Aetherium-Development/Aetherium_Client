package club.aetherium.socket.packet.impl.serverbound;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class UserInfoPacket extends AetheriumPacket {

    private String mcUsername;
    private String equippedCape;

    public UserInfoPacket(String mcUsername, String equippedCape) {
        super(PacketDirection.SERVERBOUND);
        this.mcUsername = mcUsername;
        this.equippedCape = equippedCape;
    }

    public String getMcUsername() {
        return mcUsername;
    }

    public String getEquippedCape() {
        return equippedCape;
    }

}
