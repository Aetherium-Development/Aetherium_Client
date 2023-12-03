package club.aetherium.socket.packet.impl.clienttoserver;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

public class EquipBunnyEarsPacket extends AetheriumPacket {

    private boolean equip;

    public EquipBunnyEarsPacket(boolean equip) {
        super(PacketDirection.CLIENT_TO_SERVER);
        this.equip = equip;
    }

    public boolean isEquip() {
        return equip;
    }
}
