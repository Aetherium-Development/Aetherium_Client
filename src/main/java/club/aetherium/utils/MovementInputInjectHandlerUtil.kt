package club.aetherium.utils

import club.aetherium.client.core.Aetherium
import club.aetherium.client.event.EventRender2D
import club.aetherium.client.event.EventTick
import club.aetherium.mixin.client.entity.IMixinEntityPlayerSP
import club.aetherium.mixin.client.render.IMixinGuiIngame
import club.aetherium.utils.movement.AetheriumMovementInput
import io.github.nevalackin.radbus.Listen
import net.minecraft.client.Minecraft

class MovementInputInjectHandlerUtil {
    @Listen
    fun tick(event: EventTick?) {
        if (Minecraft.getMinecraft().thePlayer != null) {
            Aetherium.bus.unsubscribe(this)
            (Minecraft.getMinecraft().thePlayer as IMixinEntityPlayerSP).`aetherium$setMovementInput`(
                AetheriumMovementInput(Minecraft.getMinecraft().gameSettings)
            )
        }
    }
}