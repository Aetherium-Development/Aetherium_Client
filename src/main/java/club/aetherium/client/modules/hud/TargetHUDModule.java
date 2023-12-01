package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.HeadRenderUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.Optional;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Target HUD", description = "Displays information about the target you're looking at.")
public class TargetHUDModule extends Module {
    @Subscribe
    public void render2d(Render2D r2d) {
        if (isEnabled()) {
            getBounding().setW(300);
            getBounding().setH(100);
            NanoVGWrapper.startFrame();
            if (mc.objectMouseOver != null) {
                if (mc.objectMouseOver.entityHit instanceof EntityPlayer) {
                    if (NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()) + 30 >= getBounding().getW()) {
                        getBounding().setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()) + 30);
                    }

                    drawBackground(getBounding().getX(), getBounding().getY(), getBounding().getW(), getBounding().getH());
                    if (AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue().equals("Gradient")) {
                        NanoVGHelper.getInstance().drawImage(HeadRenderUtil.getHeadLocation(((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()), ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName(), getBounding().getX() + 10, getBounding().getY() + 10, 80, 80, 10);
                    } else {
                        NanoVGHelper.getInstance().drawImage(HeadRenderUtil.getHeadLocation(((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()), ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName(), getBounding().getX() + 10, getBounding().getY() + 10, 80, 80, 0);
                    }
                    drawString(((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName(), getBounding().getX() + 110, getBounding().getY() + 25 + 3, 25, NanoVG.NVG_ALIGN_TOP | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
                    drawString(((EntityPlayer) mc.objectMouseOver.entityHit).getHealth() + " hearts", getBounding().getX() + 110, getBounding().getY() + 50 + 3, 22, NanoVG.NVG_ALIGN_TOP | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
                }
            }
            NanoVGWrapper.endFrame();
        }
    }
}
