package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.client.events.EventRenderHud;
import club.aetherium.client.ui.screen.ScreenEditHud;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.util.EnumChatFormatting;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Bossbar", description = "Allows you to customize the bossbar.")
public class BossbarModule extends Module {
    private int offset = 13;
    protected float zLevel;

    private float prevX, prevY;

    @Subscribe
    public void bossbarRender2d(EventRenderHud.Bossbar b) {
        ScaledResolution res = new ScaledResolution(mc);

        prevX = getBoundedRectangle().getX();
        prevY = getBoundedRectangle().getY();
        getBoundedRectangle().setX(getBoundedRectangle().getX() / res.getScaleFactor());
        getBoundedRectangle().setY(getBoundedRectangle().getY() / res.getScaleFactor());

        if(isEnabled()) b.setCanceled(true);

        if(mc.currentScreen instanceof ScreenEditHud) {
            this.renderPreview();
        } else {
            this.render();
        }

        this.getBoundedRectangle().setW(182 * res.getScaleFactor());
        this.getBoundedRectangle().setH(18 * res.getScaleFactor());
        this.getBoundedRectangle().setX(prevX);
        this.getBoundedRectangle().setY(prevY);
    }


    private void render() {
        if (BossStatus.bossName != null && BossStatus.statusBarTime > 0){
            this.mc.getTextureManager().bindTexture(Gui.icons);
            --BossStatus.statusBarTime;
            this.mc.getTextureManager().bindTexture(Gui.icons);
            int j = 182;
            this.mc.getTextureManager().bindTexture(Gui.icons);
            int l = (int)(BossStatus.healthScale * (float)(j + 1));
            drawTexturedModalRect(this.getBoundedRectangle().getX(), this.getBoundedRectangle().getY() + offset + 1, 0, 74, j, 5);
            drawTexturedModalRect(this.getBoundedRectangle().getX(), this.getBoundedRectangle().getY() + offset + 1, 0, 74, j, 5);

            if (l > 0)
            {
                drawTexturedModalRect(this.getBoundedRectangle().getX(), this.getBoundedRectangle().getY() + offset + 1, 0, 79, l, 5);
            }

            this.mc.getTextureManager().bindTexture(Gui.icons);

            String s = BossStatus.bossName;

            mc.fontRendererObj.drawStringWithShadow(s, (((182 / 2) - (mc.fontRendererObj.getStringWidth(s) / 2)) + this.getBoundedRectangle().getX()), (this.getBoundedRectangle().getY() - 10) + offset, 16777215);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(Gui.icons);
        }
    }

    private void renderPreview() {
        this.mc.getTextureManager().bindTexture(Gui.icons);
        --BossStatus.statusBarTime;
        this.mc.getTextureManager().bindTexture(Gui.icons);
        int j = 182;
        this.mc.getTextureManager().bindTexture(Gui.icons);
        int l = (int)(BossStatus.healthScale * (float)(j + 1));
        drawTexturedModalRect(this.getBoundedRectangle().getX(), this.getBoundedRectangle().getY() + offset + 1, 0, 74, j, 5);
        drawTexturedModalRect(this.getBoundedRectangle().getX(), this.getBoundedRectangle().getY() + offset + 1, 0, 74, j, 5);

        if (l > 0)
        {
            drawTexturedModalRect(this.getBoundedRectangle().getX(), this.getBoundedRectangle().getY() + offset + 1, 0, 79, l, 5);
        }

        this.mc.getTextureManager().bindTexture(Gui.icons);

        String s = EnumChatFormatting.AQUA +  "Aetherium Client";

        mc.fontRendererObj.drawStringWithShadow(s, (((182 / 2) - (mc.fontRendererObj.getStringWidth(s) / 2)) + this.getBoundedRectangle().getX()), (this.getBoundedRectangle().getY() - 10) + offset, 16777215);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(Gui.icons);
    }

    public void drawTexturedModalRect(float p_175174_0_, float xCoord, int yCoord, int minU, int minV, int maxU) {
        float f = 0.00390625F;
        float g = 0.00390625F;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos((double)(p_175174_0_ + 0.0F), (double)(xCoord + (float)maxU), (double)this.zLevel).tex((double)((float)(yCoord + 0) * f), (double)((float)(minU + maxU) * g)).endVertex();
        worldRenderer.pos((double)(p_175174_0_ + (float)minV), (double)(xCoord + (float)maxU), (double)this.zLevel).tex((double)((float)(yCoord + minV) * f), (double)((float)(minU + maxU) * g)).endVertex();
        worldRenderer.pos((double)(p_175174_0_ + (float)minV), (double)(xCoord + 0.0F), (double)this.zLevel).tex((double)((float)(yCoord + minV) * f), (double)((float)(minU + 0) * g)).endVertex();
        worldRenderer.pos((double)(p_175174_0_ + 0.0F), (double)(xCoord + 0.0F), (double)this.zLevel).tex((double)((float)(yCoord + 0) * f), (double)((float)(minU + 0) * g)).endVertex();
        tessellator.draw();
    }
}
