package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "daycounter", category = IMetadata.Category.HUD)
public class ModuleDayCounter extends AbstractModule {
    public ModuleDayCounter() {
        super();
    }

    @Override
    public String getText() {
        if (mc.theWorld != null && mc.theWorld.getWorldInfo() != null) {
            long time = mc.theWorld.getWorldInfo().getWorldTime() / 24000L;
            return time + " Day" + (time != 1L ? "s" : "");
        } else {
            return "0 Days";
        }
    }
}