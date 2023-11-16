package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.setting.type.BooleanSetting
import club.aetherium.utils.movement.AetheriumMovementInput

@IMetadata(key = "togglesprintsneak", category = IMetadata.Category.GENERAL)
class ModuleToggleSprintSneak : AbstractModule() {

    var toggleSneak: BooleanSetting?
    var toggleSprint: BooleanSetting?
    var flyBoost = false
    var flyBoostFactor = 1f
    var keyHoldTicks = 7
    var shiftToggled = false

    init {
        toggleSneak = addSetting(BooleanSetting(true, "togglesneak"))
        toggleSprint = addSetting(BooleanSetting(true, "togglesprint"))
    }

    override val text: String
        get() = AetheriumMovementInput.INSTANCE.getDisplayText()
}