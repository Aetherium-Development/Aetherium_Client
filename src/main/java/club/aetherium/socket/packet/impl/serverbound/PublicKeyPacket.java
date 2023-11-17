package club.aetherium.socket.packet.impl.serverbound;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

import java.security.PublicKey;

public class PublicKeyPacket extends AetheriumPacket {

    private PublicKey publicKey;

    public PublicKeyPacket(PublicKey publicKey) {
        super(PacketDirection.SERVERBOUND);
        this.publicKey = publicKey;
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }
}
