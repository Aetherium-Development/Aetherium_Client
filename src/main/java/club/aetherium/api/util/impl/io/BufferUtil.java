package club.aetherium.api.util.impl.io;

import club.aetherium.api.util.Utility;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class BufferUtil implements Utility {
    public static ByteBuffer getResourceBytes(ResourceLocation resource, int bufferSize) throws IOException {
        ByteBuffer buffer;
        InputStream source = mc.getResourceManager().getResource(resource).getInputStream();
        ReadableByteChannel rbc = Channels.newChannel(source);

        buffer = BufferUtils.createByteBuffer(bufferSize);

        while (true) {
            int bytes = rbc.read(buffer);

            if (bytes == -1) {
                break;
            }

            if (buffer.remaining() == 0) {
                ByteBuffer newBuffer = BufferUtils.createByteBuffer(buffer.capacity() * 3 / 2);
                buffer.flip();
                newBuffer.put(buffer);
                buffer = newBuffer;
            }
        }

        buffer.flip();
        return MemoryUtil.memSlice(buffer);
    }
}