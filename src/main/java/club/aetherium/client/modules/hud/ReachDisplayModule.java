package club.aetherium.client.modules.hud;

import club.aetherium.api.event.PlayerEvent;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Reach Display Module
 *
 * @author zslddd
 * @date 02-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Reach Display", description = "Display your reach on the screen")
public class ReachDisplayModule extends Module {
    private double reach = 0;
    private long lastAttackTime = 0;

    private final DecimalFormat formatter = new DecimalFormat("0.00");

    @Override
    public String getText() {
        return "Reach: " + formatter.format(reach) + "m";
    }

    @Subscribe
    public void onAttack(PlayerEvent.Attack event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.objectMouseOver != null && mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && mc.objectMouseOver.entityHit.getEntityId() == event.getTarget().getEntityId()) {
            final Vec3 vec3 = mc.getRenderViewEntity().getPositionEyes(1.0F);
            reach = mc.objectMouseOver.hitVec.distanceTo(vec3);
        }
        lastAttackTime = System.currentTimeMillis();
    }
}
