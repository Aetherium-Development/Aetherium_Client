package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventRenderHud;
import club.aetherium.client.ui.screen.hudeditor.HudEditor;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
@ModuleMetadata(name = "Armor Status", description = "Displays the status of your Armor")
public class ArmorStatusModule extends Module {
    @Subscribe
    public void onEvent(EventRenderHud r2d) {
        if(!this.isEnabled())  return;

        boolean itemStackIsNull = true;

        for (int i = 0; i < this.mc.thePlayer.inventory.armorInventory.length; i++)
        {
            ItemStack itemStack = this.mc.thePlayer.inventory.armorInventory[i];

            if (itemStack != null)
            {
                itemStackIsNull = false;
            }
        }

        if(this.mc.thePlayer.inventory.armorInventory.length > 0 && !itemStackIsNull) {
            NanoVGWrapper.startFrame();
            drawBackground(getBoundedRectangle().getX(), getBoundedRectangle().getY(), getBoundedRectangle().getW(), getBoundedRectangle().getH());
            NanoVGWrapper.endFrame();
        }

        if (!(itemStackIsNull))
        {
            int color = Color.WHITE.getRGB();

            getBoundedRectangle().setW(125);
            getBoundedRectangle().setH(150);

            int offset = 3;
            GlStateManager.pushMatrix();

            ScaledResolution window = new ScaledResolution(mc);
            GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
            GlStateManager.scale(2F, 2F, 2F);


            for (int i = 0; i < this.mc.thePlayer.inventory.armorInventory.length; i++) {
                ItemStack itemStack = this.mc.thePlayer.inventory.armorInventory[i];

                if (itemStack != null)
                {
                    this.mc.getRenderItem().renderItemAndEffectIntoGUI(itemStack, (int) ((getBoundedRectangle().getX() + 15) / 2F), (int) ((int) (((int) (getBoundedRectangle().getY() + 15) + 2 + (offset * 30))) / 2F));
                }

                offset--;
            }

            GlStateManager.popMatrix();
            GlStateManager.color(1, 1, 1, 1);
            GlStateManager.enableAlpha();

            offset = 3;
            NanoVGWrapper.startFrame();

            for (int i = 0; i < this.mc.thePlayer.inventory.armorInventory.length; i++)
            {
                ItemStack itemStack = this.mc.thePlayer.inventory.armorInventory[i];

                if (itemStack != null)
                {
                    if (itemStack.isItemStackDamageable())
                    {
                        drawString((int) (((itemStack.getMaxDamage() - itemStack.getItemDamage()) / (float) itemStack.getMaxDamage()) * 100) + "%", getBoundedRectangle().getX() + (50), getBoundedRectangle().getY() + 20  + (offset * (30)), 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, new Color(color, true));
                    }
                }

                offset--;
            }
            NanoVGWrapper.endFrame();
        }
    }
}