package club.aetherium.api.cosmetic.impl;


import club.aetherium.api.cosmetic.CosmeticsHandler;
import club.aetherium.api.cosmetic.loader.Obj;
import club.aetherium.client.AetheriumClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

import java.io.IOException;

public class CosmeticTopHat extends CosmeticsHandler {
    private Obj model;

    public CosmeticTopHat() {
        super("TopHat", CosmeticsType.HAT);
        try {
            model =  AetheriumClient.getInstance().getObjLoader().loadModel(Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation("aetherium/cosmetic" +
                    "/hat/strawhat.obj")).getInputStream(), null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void render(Entity entityIn, ModelRenderer modelRenderer) {
//        System.out.println(getName());

        GlStateManager.pushMatrix();

//            GlStateManager.translate(0.0, 0.06, 0.0);
//        }

        if (modelRenderer.rotateAngleZ != 0.0F) {
            GlStateManager.rotate(modelRenderer.rotateAngleZ * (180F / (float) Math.PI), 0.0F, 0.0F, 1.0F);
        }

        if (modelRenderer.rotateAngleY != 0.0F) {
            GlStateManager.rotate(modelRenderer.rotateAngleY * (180F / (float) Math.PI), 0.0F, 1.0F, 0.0F);
        }

        if (modelRenderer.rotateAngleX != 0.0F) {
            GlStateManager.rotate(modelRenderer.rotateAngleX * (180F / (float) Math.PI), 1.0F, 0.0F, 0.0F);
        }

        GlStateManager.rotate(180, 0f, 1.0f, 0f);
        if(entityIn.isSneaking()) {
            GlStateManager.translate(0f, -0.3f, 0f);
        } else {
            GlStateManager.translate(0f, -0.55f, 0f);
        }
//        GlStateManager.rotate(180, 0, 0, 0);
//        GlStateManager.scale(0.6F, 0.6F, 1F);
        GlStateManager.color(255, 255, 255, 255);
        Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/cosmetic/hat/strawhat.png"));
        AetheriumClient.getInstance().getObjLoader().renderVBO(model);
        GlStateManager.popMatrix();
    }

    @Override
    public void render(Entity entityIn, ModelRenderer modelRenderer, float pTicks) {

    }
}