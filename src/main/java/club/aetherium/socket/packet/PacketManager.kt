package club.aetherium.socket.packet

import club.aetherium.socket.packet.impl.client.LoginPacket
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

class PacketManager {
    private var localSerializersModule: SerializersModule = SerializersModule {
        polymorphic(Packet::class) {
            subclass(LoginPacket::class, LoginPacket.serializer())
        }
    }

    fun serializePacket(packet: Packet): String {
        val json = Json {
            this.serializersModule = localSerializersModule
            encodeDefaults = true
        }

        return json.encodeToString(packet)
    }

    fun deserializePacket(jsonString: String): Packet? {
        val json = Json {
            this.serializersModule = localSerializersModule
            encodeDefaults = true
        }

        return try {
            json.decodeFromString(jsonString)
        } catch (e: Exception) {
            null
        }
    }
}