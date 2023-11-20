package club.aetherium.socket.packet.impl.servertoclient;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class UserInfoPacket extends AetheriumPacket {

    private String mcUsername;
    private String equippedCape;
    private int rank;

    public UserInfoPacket(String mcUsername, String equippedCape, int rank) {
        super(PacketDirection.SERVER_TO_CLIENT);
        this.mcUsername = mcUsername;
        this.equippedCape = equippedCape;
        this.rank = rank;
    }

    public String getMcUsername() {
        return mcUsername;
    }

    public String getEquippedCape() {
        return equippedCape;
    }

}
