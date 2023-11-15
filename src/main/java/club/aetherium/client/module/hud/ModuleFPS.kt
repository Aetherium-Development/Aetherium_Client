package club.aetherium.client.module.hud

import club.aetherium.api.module.AbstractModule
import club.aetherium.api.module.annotation.IMetadata
import net.minecraft.client.Minecraft

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "fps", category = IMetadata.Category.MISC)
class ModuleFPS : AbstractModule() {
    override val text: String
        get() = "${Minecraft.getDebugFPS()} FPS"
}