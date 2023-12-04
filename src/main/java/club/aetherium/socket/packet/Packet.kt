package club.aetherium.socket.packet

import kotlinx.serialization.Serializable

@Serializable
abstract class Packet {
    abstract fun process()
}