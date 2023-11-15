package club.aetherium.client.module.general

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import club.aetherium.api.setting.type.BooleanSetting
import club.aetherium.client.event.EventTick
import io.github.nevalackin.radbus.Listen
import net.minecraft.client.settings.KeyBinding

@IMetadata(key = "tnttimer", category = IMetadata.Category.GENERAL)
class ModuleToggleSprintSneak : AbstractModule() {

    var toggledSprint: BooleanSetting?
    var toggledSneak: BooleanSetting?

    init {
        toggledSprint = addSetting(BooleanSetting(true, "togglesprint"))
        toggledSneak = addSetting(BooleanSetting(true, "togglesneak"))
    }

    @Listen
    fun sprint(event: EventTick) {
        if(!state()) return;
        KeyBinding.setKeyBindState(mc.gameSettings.keyBindSprint.keyCode, toggledSprint?.value?.equals(true) == true);
       // KeyBinding.setKeyBindState(mc.gameSettings.keyBindSneak.keyCode, toggledSneak?.value?.equals(true) == true);
    }
}