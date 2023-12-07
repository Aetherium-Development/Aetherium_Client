package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.client.events.EventRenderHud;
import com.google.common.eventbus.Subscribe;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityHorse;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;
import java.text.DecimalFormat;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Horse Stats", description = "Displays the stats of the horse you're riding.")
public class HorseStatusModule extends Module {
    private final DecimalFormat df = new DecimalFormat("0.0");

    @Subscribe
    public void render2d(EventRenderHud r2d) {
        if(!isEnabled()) return;
        getBoundedRectangle().setW(220);
        getBoundedRectangle().setH(75);

        if(mc.objectMouseOver.entityHit instanceof EntityHorse) {
            EntityHorse horse = (EntityHorse) mc.objectMouseOver.entityHit;

            if(mc.playerController.isRidingHorse()) return;

            drawBackground(getBoundedRectangle().getX(), getBoundedRectangle().getY() - 3, getBoundedRectangle().getW(), getBoundedRectangle().getH());

            drawString("Speed: " + getHorseSpeedRounded(horse.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue()) + " m/s", getBoundedRectangle().getX() + 10, getBoundedRectangle().getY() + 10, 25
                    , NanoVG.NVG_ALIGN_TOP | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
            drawString("Jump: " +  df.format(horse.getHorseJumpStrength() * 5.5) + " Blocks", getBoundedRectangle().getX() + 10, getBoundedRectangle().getY() + 37, 25
                    , NanoVG.NVG_ALIGN_TOP | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
        }
    }

    private String getHorseSpeedRounded(double baseSpeed) {
        final float factor = 43.1703703704f;

        float speed = (float) (baseSpeed * factor);

        return df.format(speed);
    }
}
