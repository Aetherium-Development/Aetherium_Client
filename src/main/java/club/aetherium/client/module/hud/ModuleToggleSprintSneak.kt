package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.setting.type.BooleanSetting
import club.aetherium.mixin.client.entity.IMixinEntityPlayerSP
import club.aetherium.utils.movement.AetheriumMovementInput

@IMetadata(key = "togglesprintsneak", category = IMetadata.Category.GENERAL)
class ModuleToggleSprintSneak : AbstractModule() {

    var toggleSneak: BooleanSetting?
    var toggleSprint: BooleanSetting?
    var keyHoldTicks = 7;

    init {
        toggleSneak = addSetting(BooleanSetting(true, "togglesneak"))
        toggleSprint = addSetting(BooleanSetting(true, "togglesprint"))
    }

    override val text: String
        get() = AetheriumMovementInput(mc.gameSettings).getDisplayText()
}