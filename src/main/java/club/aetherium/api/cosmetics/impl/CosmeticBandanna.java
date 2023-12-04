package club.aetherium.api.cosmetics.impl;

import club.aetherium.api.cosmetics.Cosmetic;
import club.aetherium.api.cosmetics.CosmeticType;
import club.aetherium.client.AetheriumClient;
import lombok.SneakyThrows;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

/**
 * @author refactoring
 */
public class CosmeticBandanna extends Cosmetic {
    public CosmeticBandanna() throws IOException {
            super(CosmeticType.BANDANNA, "bandanna", "Bandanna", new String[]{"Default", "Hearts"}, AetheriumClient.getInstance().getObjLoader().loadModel(
                    Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation("aetherium/cosmetic/hat/bandanas/model.obj")).getInputStream(),
                    null)
            );
    }
}
