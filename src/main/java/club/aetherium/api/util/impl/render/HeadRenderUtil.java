package club.aetherium.api.util.impl.render;

import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import lombok.SneakyThrows;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.util.ResourceLocation;

import javax.imageio.ImageIO;

public class HeadRenderUtil {
    private static final HashMap<String, BufferedImage> playerHeads = new HashMap<>();
    private static final HashMap<String, ResourceLocation> playerHeads1 = new HashMap<>();

    @SneakyThrows
    public static BufferedImage getHeadLocation(String username) {
        BufferedImage playerHead = playerHeads.get(username);
        if (!playerHeads.containsKey(username)) {
            playerHead = ImageIO.read(new URL("https://minotar.net/helm/" + username + "/64.png"));
            playerHeads.put(username, playerHead);
        } else { }
        return playerHead;
    }

    public static ResourceLocation getHeadLocationR(String username) {
        ResourceLocation playerHead = (ResourceLocation) playerHeads1.getOrDefault(username,
                new ResourceLocation("aetherium/heads/" + username + ".png"));
        if (!playerHeads.containsKey(username)) {
            ThreadDownloadImageData skinData = new ThreadDownloadImageData(null,
                    "https://minotar.net/helm/" + username + "/32.png",
                    new ResourceLocation("aetherium/heads/steve.png"), null);
            (Minecraft.getMinecraft()).getTextureManager().loadTexture(playerHead, skinData);
            playerHeads1.put(username, playerHead);
        } else { }
        return playerHead;
    }

    private static final Map<String, ResourceLocation> playerSkins = new HashMap<>();
    final static Minecraft mc = Minecraft.getMinecraft();

    public static ResourceLocation getLocationHead(String displayName) {
        ResourceLocation playerSkin = (ResourceLocation)playerSkins.getOrDefault(displayName, new ResourceLocation("aetherium/ui/heads/" + displayName + ".png"));
        if (!playerSkins.containsKey(displayName)) {
            ThreadDownloadImageData skinData = new ThreadDownloadImageData(null, "https://minotar.net/helm/" + displayName + "/32.png", new ResourceLocation("aetherium/ui/heads/steve.png"), null);
            (Minecraft.getMinecraft()).getTextureManager().loadTexture(playerSkin, skinData);
            playerSkins.put(displayName, playerSkin);
        }
        return playerSkin;
    }
}