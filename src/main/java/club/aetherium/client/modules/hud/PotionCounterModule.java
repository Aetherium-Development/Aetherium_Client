package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.util.impl.mc.PlayerUtil;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project Aetherium Client
 */
@ModuleMetadata(name = "Potion Counter", description = "Displays how many potions you have in your inventory.")
public class PotionCounterModule extends Module {
    @Override
    public String getText() {
        return "0"; // fix
//        return PlayerUtil.countHealingPotions() + " Pots";
    }
}