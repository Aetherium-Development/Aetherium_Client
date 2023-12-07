package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.HeadRenderUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventRenderHud;
import com.google.common.eventbus.Subscribe;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Target HUD", description = "Displays information about the target you're looking at.")
public class TargetHUDModule extends Module {
    @Subscribe
    public void render2d(EventRenderHud r2d) {
        if(!isEnabled()) return;
        getBoundedRectangle().setW(300);
        getBoundedRectangle().setH(100);
        NanoVGWrapper.startFrame();
        if(mc.objectMouseOver != null) {
            if(mc.objectMouseOver.entityHit instanceof EntityPlayer) {
                if(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()) + 30 >= getBoundedRectangle().getW()) {
                    getBoundedRectangle().setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()) + 30);
                }

                drawBackground(getBoundedRectangle().getX(), getBoundedRectangle().getY(), getBoundedRectangle().getW(), getBoundedRectangle().getH());
                if(AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue().equals("Gradient")) {
                    NanoVGHelper.getInstance().drawImage(HeadRenderUtil.getHeadLocation(((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()), ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName(), getBoundedRectangle().getX() + 10, getBoundedRectangle().getY() + 10, 80, 80, 10);
                } else {
                    NanoVGHelper.getInstance().drawImage(HeadRenderUtil.getHeadLocation(((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName()), ((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName(), getBoundedRectangle().getX() + 10, getBoundedRectangle().getY() + 10, 80, 80, 0);
                }
                drawString(((EntityPlayer) mc.objectMouseOver.entityHit).getGameProfile().getName(), getBoundedRectangle().getX() + 110, getBoundedRectangle().getY() + 25 + 3, 25, NanoVG.NVG_ALIGN_TOP | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
                drawString(((EntityPlayer) mc.objectMouseOver.entityHit).getHealth() + " hearts", getBoundedRectangle().getX() + 110, getBoundedRectangle().getY() + 50 + 3, 22, NanoVG.NVG_ALIGN_TOP | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
            }
        }
        NanoVGWrapper.endFrame();
    }
}
