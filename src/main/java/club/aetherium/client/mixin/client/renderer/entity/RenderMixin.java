package club.aetherium.client.mixin.client.renderer.entity;

import club.aetherium.api.util.impl.render.TagRenderer;
import club.aetherium.client.AetheriumClient;
import de.labystudio.spotifyapi.SpotifyAPI;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.awt.*;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@Mixin(Render.class)
public abstract class RenderMixin<T extends Entity> {
    @Shadow @Final protected RenderManager renderManager;

    @Shadow public abstract FontRenderer getFontRendererFromRenderManager();

    /**
     * @author ref
     * @reason ref
     */
    @Overwrite
    public void renderLivingLabel(T entityIn, String str, double x, double y, double z, int maxDistance) {
        double d0 = entityIn.getDistanceSqToEntity(renderManager.livingPlayer);

        if (d0 <= (double)(maxDistance * maxDistance))
        {
            FontRenderer fontrenderer = this.getFontRendererFromRenderManager();
            float f = 1.6F;
            float f1 = 0.016666668F * f;
            GlStateManager.pushMatrix();
            GlStateManager.translate((float)x + 0.0F, (float)y + entityIn.height + 0.5F, (float)z);
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-f1, -f1, f1);
            GlStateManager.disableLighting();
            GlStateManager.depthMask(false);
            GlStateManager.disableDepth();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            int i = 0;

            if(entityIn instanceof AbstractClientPlayer) {
                AbstractClientPlayer player = (AbstractClientPlayer) entityIn;
//                if(AetheriumClient.getInstance().getSocketClient().isLoggedIn()) {
//                    if(AetheriumClient.getInstance().getSocketClient().getUserRankList().containsKey(player.getGameProfile().getName())){
//                        int rank = AetheriumClient.getInstance().getSocketClient().getUserRankList().get(player.getGameProfile().getName());
//                        if(rank < 6) {
//                            Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/tag/" + rank + ".png"));
//                            Gui.drawModalRectWithCustomSizedTexture(-fontrenderer.getStringWidth(entityIn.getDisplayName().getFormattedText()) / 2 - 12, -2, 10, 10, 10, 10, 10, 10);
//                        }
//                        else {
//                            if(AetheriumClient.getInstance().getSocketClient().getUserPlusList().contains(player.getGameProfile().getName())) {
//                                Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/tag/plus.png"));
//                                Gui.drawModalRectWithCustomSizedTexture(-fontrenderer.getStringWidth(entityIn.getDisplayName().getFormattedText()) / 2 - 12, -2, 10, 10, 10, 10, 10, 10);
//                            }
//                            else {
//                                Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/tag/6.png"));
//                                Gui.drawModalRectWithCustomSizedTexture(-fontrenderer.getStringWidth(entityIn.getDisplayName().getFormattedText()) / 2 - 12, -2, 10, 10, 10, 10, 10, 10);
//                            }
//                        }
//                    }
//                }
            }

            if (str.equals("deadmau5"))
            {
                i = -10;
            }

            int j = fontrenderer.getStringWidth(str) / 2;
            GlStateManager.disableTexture2D();
            worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
            worldrenderer.pos((double)(-j - 1), (double)(-1 + i), 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            worldrenderer.pos((double)(-j - 1), (double)(8 + i), 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            worldrenderer.pos((double)(j + 1), (double)(8 + i), 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            worldrenderer.pos((double)(j + 1), (double)(-1 + i), 0.0D).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            tessellator.draw();
            GlStateManager.enableTexture2D();
            if(entityIn instanceof Entity) {
                TagRenderer.renderTag((Entity)entityIn, fontrenderer);
            }

//            SpotifyAPI api = AetheriumClient.getInstance().getSpotify();
//
//            if(!api.isInitialized()) api.initialize();
//
//            if(api.isConnected() && api.hasTrack()) {
//                renderString(api.getTrack().getName(), -22, -1);
//                renderString(api.getTrack().getArtist(), -22 + fontrenderer.FONT_HEIGHT + 1, new Color(120, 120, 120).getRGB());
//            }
            fontrenderer.drawString(str, -fontrenderer.getStringWidth(str) / 2, i, 553648127);
            GlStateManager.enableDepth();
            GlStateManager.depthMask(true);
            fontrenderer.drawString(str, -fontrenderer.getStringWidth(str) / 2, i, -1);
            GlStateManager.enableLighting();
            GlStateManager.disableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
        }
    }

    public void renderString(String str, int col, int i) {
        FontRenderer fontrenderer = this.getFontRendererFromRenderManager();
        int j = fontrenderer.getStringWidth(str) / 2;
        fontrenderer.drawString(str, -fontrenderer.getStringWidth(str) / 2, col, col);
        GlStateManager.enableDepth();
        GlStateManager.depthMask(true);
        fontrenderer.drawString(str, -fontrenderer.getStringWidth(str) / 2, col, i);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }
}