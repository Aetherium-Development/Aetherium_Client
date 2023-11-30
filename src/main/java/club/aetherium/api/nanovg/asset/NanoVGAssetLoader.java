package club.aetherium.api.nanovg.asset;

import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.util.impl.io.IOUtil;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.AetheriumClient;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL2;
import org.lwjgl.stb.STBImage;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class NanoVGAssetLoader {
    private static final Map<ResourceLocation, Integer> resourceMap = new HashMap<>();
    private static final Map<Integer, Integer> glResourceMap = new HashMap<>();
    private static final Map<String, Integer> bufferedResources = new HashMap<>();


    public static int loadImageAsset(ResourceLocation assetFile) throws IOException {
        if(!resourceMap.containsKey(assetFile)) {
            int[] width = {0};
            int[] height = {0};
            int[] channels = {0};

            ByteBuffer image = IOUtil.getResourceBytes(assetFile, 1024);
            ByteBuffer buffer = STBImage.stbi_load_from_memory(image, width, height, channels, 4);

            if (buffer == null) {
                return -1;
            }

            int asset = NanoVG.nvgCreateImageRGBA(NanoVGWrapper.getVg(), width[0], height[0], NanoVG.NVG_IMAGE_GENERATE_MIPMAPS, buffer);

            resourceMap.put(assetFile, asset);

            return asset;
        }

        return resourceMap.get(assetFile);
    }

    public static int loadGL(int ref, float width, float height) throws IOException {
        if(!glResourceMap.containsKey(ref)) {
            int asset = NanoVGGL2.nvglCreateImageFromHandle(NanoVGWrapper.getVg(), ref, (int)width, (int)height, NanoVG.NVG_IMAGE_NEAREST);
            glResourceMap.put(ref, asset);
            return asset;
        }

        return glResourceMap.get(ref);
    }

    public static int loadBufferedImage(BufferedImage im, String id) throws IOException {
        if(!bufferedResources.containsKey(id)) {

            int[] width = {0};
            int[] height = {0};
            int[] channels = {0};

            ByteBuffer image = IOUtil.convertBufferedImage(im);
            ByteBuffer buffer = STBImage.stbi_load_from_memory(image, width, height, channels, 4);

            if (buffer == null) {
                return -1;
            }

            int asset = NanoVG.nvgCreateImageRGBA(NanoVGWrapper.getVg(), width[0], height[0], NanoVG.NVG_IMAGE_GENERATE_MIPMAPS, buffer);

            bufferedResources.put(id, asset);
            return asset;
        }


        return bufferedResources.get(id);
    }
}