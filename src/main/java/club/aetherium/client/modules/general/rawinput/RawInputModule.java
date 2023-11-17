package club.aetherium.client.modules.general.rawinput;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.java.games.input.Controller;
import net.java.games.input.ControllerEnvironment;
import net.java.games.input.Mouse;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MouseHelper;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
@ModuleMetadata(name = "Raw Input", description = "Reduces input delay", category = MetaCategory.GENERAL)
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