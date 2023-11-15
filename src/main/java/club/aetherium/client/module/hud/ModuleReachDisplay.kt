package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.client.event.EventAttack
import com.google.common.eventbus.Subscribe
import net.minecraft.util.MovingObjectPosition
import java.text.DecimalFormat

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "reach", category = IMetadata.Category.HUD)
class ModuleReachDisplay : AbstractModule() {
    private var reach = 0.0
    private var lastAttackTime: Long = 0
    private val formatter = DecimalFormat("0.00")
    override val text: String
        get() = "Reach: " + formatter.format(reach) + "m"

    @Subscribe
    fun onAttack(event: EventAttack) {
        if (mc.objectMouseOver != null && mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && mc.objectMouseOver.entityHit.entityId == event.target.entityId) {
            val vec3 = mc.renderViewEntity.getPositionEyes(1.0f)
            reach = mc.objectMouseOver.hitVec.distanceTo(vec3)
        }
        lastAttackTime = System.currentTimeMillis()
    }
}