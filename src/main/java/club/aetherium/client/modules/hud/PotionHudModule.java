package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.client.events.EventRenderHud;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.Collection;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Potion HUD", description = "Displays the current potions on the HUD.")
public class PotionHudModule extends Module {
    private float zLevelFloat;

    public void drawTexturedModalRect(int x, int y, int textureX, int textureY, int width, int height) {
        float f = 0.00390625F;
        float f1 = 0.00390625F;

        GL11.glBegin(GL11.GL_QUADS);
        {
            GL11.glTexCoord2f((float) (textureX + 0) * f, (float) (textureY + height) * f1);
            GL11.glVertex3f(x + 0, y + height, this.zLevelFloat);

            GL11.glTexCoord2f((float) (textureX + width) * f, (float) (textureY + height) * f1);
            GL11.glVertex3f(x + width, y + height, this.zLevelFloat);

            GL11.glTexCoord2f((float) (textureX + width) * f, (float) (textureY + 0) * f1);
            GL11.glVertex3f(x + width, y + 0, this.zLevelFloat);

            GL11.glTexCoord2f((float) (textureX + 0) * f, (float) (textureY + 0) * f1);
            GL11.glVertex3f(x + 0, y + 0, this.zLevelFloat);
        }
        GL11.glEnd();
    }


    @Subscribe
    public void onModuleRender(EventRenderHud event) {
        int offsetX = 21;
        int offsetY = 14;
        int i = 80;
        int i2 = 16;
        Collection<PotionEffect> collection = this.mc.thePlayer.getActivePotionEffects();

        if (!collection.isEmpty())
        {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableLighting();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1f/getResolution().getScaleFactor(), 1f/getResolution().getScaleFactor(), 1f);
            GL11.glTranslatef(getBoundedRectangle().getX(), getBoundedRectangle().getY(), 0.0f);
            GL11.glScalef(1.5f, 1.5f, 1.0f);
            GL11.glTranslatef(-getBoundedRectangle().getX(), -getBoundedRectangle().getY(), 0.0f);
            int l = 33;


            if (collection.size() > 5)
            {
                l = 132 / (collection.size() - 1);
            }

            for (PotionEffect potioneffect : this.mc.thePlayer.getActivePotionEffects())
            {
                Potion potion = Potion.potionTypes[potioneffect.getPotionID()];
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

                if (potion.hasStatusIcon())
                {
                    Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("textures/gui/container/inventory.png"));
                    int i1 = potion.getStatusIconIndex();
                    drawTexturedModalRect((int)(getBoundedRectangle().getX() + offsetX) - 20, (int)(getBoundedRectangle().getY() + i2) - offsetY, 0 + i1 % 8 * 18, 198 + i1 / 8 * 18, 18, 18);
                }

                String s1 = I18n.format(potion.getName(), new Object[0]);
                if (potioneffect.getAmplifier() == 1)
                {
                    s1 = s1 + " " + I18n.format("enchantment.level.2", new Object[0]);
                }
                else if (potioneffect.getAmplifier() == 2)
                {
                    s1 = s1 + " " + I18n.format("enchantment.level.3", new Object[0]);
                }
                else if (potioneffect.getAmplifier() == 3)
                {
                    s1 = s1 + " " + I18n.format("enchantment.level.4", new Object[0]);
                }

                drawString(s1, getBoundedRectangle().getX() + offsetX, (getBoundedRectangle().getY() + i2) - offsetY, 24, NanoVGHelper.Alignment.LT, Color.WHITE);
                String s = Potion.getDurationString(potioneffect);
                drawString(s, getBoundedRectangle().getX() + offsetX, (getBoundedRectangle().getY() + i2 + 10) - offsetY, 24, NanoVGHelper.Alignment.LT, Color.WHITE);
                i2 += l;
            }
            GlStateManager.popMatrix();
        }
    }
}
