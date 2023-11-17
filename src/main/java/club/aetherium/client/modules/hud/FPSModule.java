package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;

/**
 * A test module. for testing.
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "FPS", description = "Display your FPS on the screen")
public class FPSModule extends Module {
    @Override
    public String getText() {
        return Minecraft.getDebugFPS() + " FPS";
    }
}