package club.aetherium.socket.packet;

import java.io.Serializable;

public class AetheriumPacket implements Serializable {
    private PacketDirection direction;

    public AetheriumPacket(PacketDirection direction){
        this.direction = direction;
    }

    public PacketDirection getDirection() {
        return direction;
    }

}
