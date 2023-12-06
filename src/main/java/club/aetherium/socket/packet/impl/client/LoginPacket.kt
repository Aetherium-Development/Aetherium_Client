package club.aetherium.socket.packet.impl.client

import club.aetherium.socket.packet.Packet
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("LoginPacket")
class LoginPacket(
    @SerialName("username") val username: String,
    @SerialName("hashedPassword") val hashedPassword: String
) : Packet() {
    override fun process() {
    }
}