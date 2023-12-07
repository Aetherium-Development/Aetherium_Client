package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.client.events.EventRenderHud;
import com.google.common.eventbus.Subscribe;
import net.minecraft.util.MathHelper;

import java.awt.*;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Compass", description = "Renders a horizontal compass on the HUD.")
public class CompassModule extends Module {
    @Subscribe
    public void r2d(EventRenderHud r2d) {
        if(!isEnabled()) return;
        NanoVGWrapper.startFrame();
        int angle = (int) MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw) * -1 - 360;
        int angle2 = (int) MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw) * -1 - 360;
        int angle3 = (int) MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw) * -1 - 360;
        int angle4 = (int) MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw) * -1 - 360;
        int angle5 = (int) MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw) * -1 - 360;
        int angle6 = (int) MathHelper.wrapAngleTo180_float(mc.thePlayer.rotationYaw) * -1 - 360;
        float width = 500;

        drawBackground(getBoundedRectangle().getX(), getBoundedRectangle().getY(), getBoundedRectangle().getW(), getBoundedRectangle().getH());

        NanoVGHelper.getInstance().scissor(getBoundedRectangle().getX(), getBoundedRectangle().getY(), getBoundedRectangle().getW(), getBoundedRectangle().getH());

        for(int i = 0; i<=2; i++) {
            for(double d = 0.0D; d<= 1.5D; d+=0.5D) {

                String s = "W";

                if(d == 0.0D) {
                    s = "S";
                }

                if(d == 1.0D) {
                    s = "N";
                }


                if(d == 1.5D) {
                    s = "E";
                }

                NanoVGHelper.getInstance().drawRect(this.getBoundedRectangle().getX() + (width / 2) + angle - 2F, getBoundedRectangle().getY(), 4, 18, -1);
                NanoVGHelper.getInstance().drawRect(this.getBoundedRectangle().getX() + (width / 2) + angle + 12F, getBoundedRectangle().getY(), 4, 12, -1);
                NanoVGHelper.getInstance().drawRect(this.getBoundedRectangle().getX() + (width / 2) + angle + 26F, getBoundedRectangle().getY(), 4, 12, -1);
                NanoVGHelper.getInstance().drawRect(this.getBoundedRectangle().getX() + (width / 2) + angle - 16F, getBoundedRectangle().getY(), 4, 12, -1);
                NanoVGHelper.getInstance().drawRect(this.getBoundedRectangle().getX() + (width / 2) + angle - 30F, getBoundedRectangle().getY(), 4, 12, -1);

                drawString(s, this.getBoundedRectangle().getX() + (width / 2) + angle + 0.2f, this.getBoundedRectangle().getY() + 35, 27f, NanoVGHelper.Alignment.CENTER, Color.WHITE);

                angle+= 90;
            }
        }

        this.getBoundedRectangle().setW(width);
        this.getBoundedRectangle().setH(60);

        NanoVGHelper.getInstance().clearScissors();
        NanoVGWrapper.endFrame();
    }
}
