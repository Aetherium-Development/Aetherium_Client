package club.aetherium.socket.packet.impl.clientbound;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class EquipCapePacket extends AetheriumPacket {

    private String cape;

    public EquipCapePacket(String cape) {
        super(PacketDirection.CLIENTBOUND);
        this.cape = cape;
    }

    public String getCape() {
        return cape;
    }

}
