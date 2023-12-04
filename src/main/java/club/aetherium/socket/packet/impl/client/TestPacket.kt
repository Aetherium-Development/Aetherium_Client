package club.aetherium.socket.packet.impl.client

import club.aetherium.socket.packet.Packet
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("TestPacket")
class TestPacket(
    @SerialName("test") val test: String
) : Packet() {
    override fun process() {
    }
}