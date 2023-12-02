package club.aetherium.socket.packet.impl.clienttoserver;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class EquipBunnyEarsPacket extends AetheriumPacket {

    public EquipBunnyEarsPacket() {
        super(PacketDirection.CLIENT_TO_SERVER);
    }

}
