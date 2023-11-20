package club.aetherium.socket.packet.impl.clienttoserver;

import club.aetherium.socket.packet.AetheriumPacket;
import club.aetherium.socket.packet.PacketDirection;

import java.security.PublicKey;

public class PublicKeyPacket extends AetheriumPacket {

    private PublicKey publicKey;

    public PublicKeyPacket(PublicKey publicKey) {
        super(PacketDirection.CLIENT_TO_SERVER);
        this.publicKey = publicKey;
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }
}
