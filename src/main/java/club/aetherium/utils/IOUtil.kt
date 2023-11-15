package club.aetherium.utils

import org.lwjgl.BufferUtils.createByteBuffer
import org.lwjgl.system.MemoryUtil.memSlice
import java.nio.ByteBuffer
import java.nio.channels.Channels
import java.nio.channels.ReadableByteChannel


object IOUtil {
    fun readResource(resource:String, size:Int=1024) : ByteBuffer {
        var buffer: ByteBuffer
        val source = javaClass.getResourceAsStream(resource)
        val rbc: ReadableByteChannel = Channels.newChannel(source)

        buffer = createByteBuffer(size)

        while (true) {
            val bytes = rbc.read(buffer)
            if (bytes == -1) {
                break
            }
            if (buffer.remaining() == 0) {
                val newBuffer: ByteBuffer = createByteBuffer(buffer.capacity() * 3 / 2)
                buffer.flip()
                newBuffer.put(buffer)
                buffer = newBuffer
            }
        }

        buffer.flip()
        return memSlice(buffer)
    }
}