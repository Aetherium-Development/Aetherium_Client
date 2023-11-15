package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.client.event.EventAttack;
import com.google.common.eventbus.Subscribe;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

import java.text.DecimalFormat;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "reach", category = IMetadata.Category.HUD)
public class ModuleReachDisplay extends AbstractModule {
    private double reach = 0;
    private long lastAttackTime = 0;

    private final DecimalFormat formatter = new DecimalFormat("0.00");

    public ModuleReachDisplay() {
        super();
    }

    @Override
    public String getText() {
        return "Reach: " + formatter.format(reach) + "m";
    }

    @Subscribe
    public void onAttack(EventAttack event) {
        if (mc.objectMouseOver != null && mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && mc.objectMouseOver.entityHit.getEntityId() == event.getTarget().getEntityId()) {
            final Vec3 vec3 = mc.getRenderViewEntity().getPositionEyes(1.0F);
            reach = mc.objectMouseOver.hitVec.distanceTo(vec3);
        }
        lastAttackTime = System.currentTimeMillis();
    }
}