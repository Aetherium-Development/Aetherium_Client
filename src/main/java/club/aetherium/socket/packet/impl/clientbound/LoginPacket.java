package club.aetherium.socket.packet.impl.clientbound;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class LoginPacket extends AetheriumPacket {
    private String username;
    private String password;
    public LoginPacket(String username, String password) {
        super(PacketDirection.CLIENTBOUND);
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
