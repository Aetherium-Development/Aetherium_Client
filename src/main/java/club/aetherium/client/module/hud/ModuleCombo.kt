package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.client.event.EventAttack
import club.aetherium.client.event.EventDamage
import io.github.nevalackin.radbus.Listen

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "combo", category = IMetadata.Category.HUD)
class ModuleCombo : AbstractModule() {
    private var hitTime: Long = -1
    private var combo = 0
    private var target = 0
    override val text: String
        get() {
            if (System.currentTimeMillis() - hitTime > 2000) {
                combo = 0
            }
            return getComboText(false)
        }

    fun dealHit() {
        combo++
        target = -1
        hitTime = System.currentTimeMillis()
    }

    fun takeHit() {
        combo = 0
    }

    @Listen
    fun onEntityAttack(event: EventAttack) {
        target = event.target.entityId
    }

    @Listen
    fun onEntityDamage(event: EventDamage) {
        if (event.target.entityId == target) {
            dealHit()
        } else if (event.target === mc.thePlayer) {
            takeHit()
        }
    }

    fun getComboText(dummy: Boolean): String {
        return if (dummy || combo == 0) {
            "No Combo"
        } else if (combo == 1) {
            "1 Combo"
        } else {
            String.format("%s Combo", combo)
        }
    }
}