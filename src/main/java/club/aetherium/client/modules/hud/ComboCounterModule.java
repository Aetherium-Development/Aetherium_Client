package club.aetherium.client.modules.hud;

import club.aetherium.client.events.EventPlayer;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Combo", description = "Display your combos on the screen")
public class ComboCounterModule extends Module {
    private long hitTime = -1;
    private int combo, target;


    @Override
    public String getText() {
        if (System.currentTimeMillis() - hitTime > 2000) {
            combo = 0;
        }
        return getComboText(false);
    }

    public void dealHit() {
        combo++;
        target = -1;
        hitTime = System.currentTimeMillis();
    }

    public void takeHit() {
        combo = 0;
    }

    @Subscribe
    public void onEntityAttack(EventPlayer.Attack event) {
        target = event.getTarget().getEntityId();
    }

    @Subscribe
    public void onEntityDamage(EventPlayer.Damage event) {
        if (event.getTarget().getEntityId() == target) {
            dealHit();
        } else if (event.getTarget() == Minecraft.getMinecraft().thePlayer) {
            takeHit();
        }
    }

    public String getComboText(boolean dummy) {
        if (dummy || combo == 0) {
            return "No Combo";
        } else if (combo == 1) {
            return "1 Combo";
        } else {
            return String.format("%s Combo", combo);
        }
    }

}