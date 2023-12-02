package club.aetherium.socket.packet.impl.clienttoserver;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class EquipBandanaPacket extends AetheriumPacket {

    private String bandana;

    public EquipBandanaPacket(String bandana) {
        super(PacketDirection.CLIENT_TO_SERVER);
        this.bandana = bandana;
    }

    public String getBandana() {
        return bandana;
    }

}
