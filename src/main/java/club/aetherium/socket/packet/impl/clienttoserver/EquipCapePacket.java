package club.aetherium.socket.packet.impl.clienttoserver;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class EquipCapePacket extends AetheriumPacket {

    private String cape;

    public EquipCapePacket(String cape) {
        super(PacketDirection.CLIENT_TO_SERVER);
        this.cape = cape;
    }

    public String getCape() {
        return cape;
    }

}
