package club.aetherium.api.util.impl.render;

import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.HashMap;

import lombok.SneakyThrows;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.util.ResourceLocation;

import javax.imageio.ImageIO;

public class HeadRenderUtil {
    private static final HashMap<String, BufferedImage> playerHeads = new HashMap<>();

    @SneakyThrows
    public static BufferedImage getHeadLocation(String username) {
        BufferedImage playerHead = playerHeads.get(username);
        if (!playerHeads.containsKey(username)) {
            playerHead = ImageIO.read(new URL("https://minotar.net/helm/" + username + "/64.png"));
            playerHeads.put(username, playerHead);
        } else { }
        return playerHead;
    }
}