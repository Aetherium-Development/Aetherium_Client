package club.aetherium.client.modules.general.rawinput;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MouseHelper;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
@ModuleMetadata(name = "Raw Input", description = "Reduces input delay", category = ModuleCategory.GENERAL)
public class RawInputModule extends Module {
    @Override
    public void onEnable() {
        Minecraft.getMinecraft().mouseHelper = new RawInputHelper();

        RawInputThread rawInputThread = new RawInputThread();
        rawInputThread.start();
    }

    @Override
    public void onDisable() {
        mc.mouseHelper = new MouseHelper();
    }
}