package club.aetherium.socket

import club.aetherium.socket.packet.Packet
import club.aetherium.socket.packet.PacketManager
import org.java_websocket.client.WebSocketClient
import org.java_websocket.handshake.ServerHandshake
import java.lang.Exception
import java.net.URI

class SocketConnection(server: Server) : WebSocketClient(URI(server.address)) {
    private val packetManager = PacketManager()

    override fun onOpen(handshakedata: ServerHandshake?) {
        println("Connected to server!")
    }

    override fun onMessage(message: String?) {
        println("Messaged Received: $message")
        if (message != null) {
            packetManager.deserializePacket(message)?.process()
        }
    }

    override fun onClose(code: Int, reason: String?, remote: Boolean) {
        println("Lost connection to server!")
    }

    override fun onError(ex: Exception?) {
        ex!!.printStackTrace()
    }

    fun sendPacket(packet: Packet) {
        send(packetManager.serializePacket(packet))
    }
}