package club.aetherium.api.cosmetic.impl;


import club.aetherium.api.cosmetic.CosmeticsHandler;
import club.aetherium.api.cosmetic.loader.Obj;
import club.aetherium.client.AetheriumClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

public class CosmeticBandana extends CosmeticsHandler {
    private Obj model;

    public CosmeticBandana() {
        super("Bandana", CosmeticsType.HAT);
        try {
            model =  AetheriumClient.getInstance().getObjLoader().loadModel(Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation("aetherium/cosmetic" +
                    "/hat/bandanas/model.obj")).getInputStream(), null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void render(Entity entityIn, ModelRenderer modelRenderer) {
        if(canUserWearCosmetic((EntityPlayer) entityIn)) {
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

            if(entityIn.isSneaking()) {
                GlStateManager.translate(0f, 0.26f, 0f);
            }

            GlStateManager.scale(1.1f, 1.1f, 1.1f);
            GlStateManager.color(255, 255, 255, 255);
            GlStateManager.rotate(- 90, 0, 1.0f, 0);

            Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/cosmetic/hat/bandanas/texture/" + getTexture((EntityPlayer) entityIn) + ".png"));
            AetheriumClient.getInstance().getObjLoader().renderVBO(model);
            GlStateManager.popMatrix();
        }
    }

    @Override
    public void render(Entity entityIn, ModelRenderer modelRenderer, float pTicks) {

    }
}