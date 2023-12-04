package club.aetherium.api.cosmetics;

import club.aetherium.api.cosmetic.loader.Obj;
import club.aetherium.client.AetheriumClient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

/**
 * @author refactoring
 */
@Getter @AllArgsConstructor
public abstract class Cosmetic {
    private CosmeticType type;
    private String id, name;
    private String[] textures;
    private Obj model;

    protected boolean canUserWearCosmetic() {
        return true; // TODO for ThePython & Spectra: Implement socket
    }

    public String getTexture(EntityPlayer entity) {
        return textures[0]; // TODO for ThePython & Spectra: Implement socket
    }

    public void render(EntityPlayer entity, ModelRenderer modelRenderer) {
        if(canUserWearCosmetic()) {
            GlStateManager.pushMatrix();

            if (modelRenderer.rotateAngleZ != 0.0F) {
                GlStateManager.rotate(modelRenderer.rotateAngleZ * (180F / (float) Math.PI), 0.0F, 0.0F, 1.0F);
            }

            if (modelRenderer.rotateAngleY != 0.0F) {
                GlStateManager.rotate(modelRenderer.rotateAngleY * (180F / (float) Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (modelRenderer.rotateAngleX != 0.0F) {
                GlStateManager.rotate(modelRenderer.rotateAngleX * (180F / (float) Math.PI), 1.0F, 0.0F, 0.0F);
            }

            GlStateManager.translate(0f, -0.4f, 0f);

            if(entity.isSneaking()) {
                GlStateManager.translate(0f, 0.26f, 0f);
            }

            GlStateManager.scale(1.1f, 1.1f, 1.1f);
            GlStateManager.color(255, 255, 255, 255);
            GlStateManager.rotate(- 90, 0, 1.0f, 0);

            Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/cosmetic/hat/bandanas/texture/" + getTexture((EntityPlayer) entity) + ".png"));
            AetheriumClient.getInstance().getObjLoader().renderVBO(model);
            GlStateManager.popMatrix();
        }
    }
}
