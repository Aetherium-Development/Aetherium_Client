package club.aetherium.socket.packet;

public class AetheriumPacket {
    private PacketDirection direction;

    public AetheriumPacket(PacketDirection direction){
        this.direction = direction;
    }

    public PacketDirection getDirection() {
        return direction;
    }

}
