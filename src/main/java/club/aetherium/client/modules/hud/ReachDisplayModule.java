package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;

import java.math.BigDecimal;
import java.math.RoundingMode;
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
    private ArrayList<Double> reachList = new ArrayList<>();
    boolean pointed = false;

    @Override
    public String getText() {
        if (!pointed) reachList.clear();

        Minecraft mc = Minecraft.getMinecraft();
        MovingObjectPosition target = mc.objectMouseOver;

        if (target != null && target.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY) {
            Entity targetedEntity = target.entityHit;
            double reach = calculateReach(mc.thePlayer, targetedEntity);
            return "Reach: " + reach + "m";
        } else {
            pointed = false;
            return "Reach: None";
        }
    }

    private double calculateReach(Entity player, Entity target) {
        double dx = target.posX - player.posX;
        double dy = target.posY - player.posY + player.getEyeHeight();
        double dz = target.posZ - player.posZ;
        return round(Math.sqrt(dx * dx + dy * dy + dz * dz), 2);
    }

    private double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();
        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}
