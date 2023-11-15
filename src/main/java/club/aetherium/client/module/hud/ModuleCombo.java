package club.aetherium.client.module.hud;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.client.event.Event;
import club.aetherium.client.event.EventAttack;
import club.aetherium.client.event.EventDamage;
import io.github.nevalackin.radbus.Listen;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "combo", category = IMetadata.Category.HUD)
public class ModuleCombo extends AbstractModule {

    public ModuleCombo() {
        super();
    }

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

    @Listen
    public void onEntityAttack(EventAttack event) {
        target = event.getTarget().getEntityId();
    }

    @Listen
    public void onEntityDamage(EventDamage event) {
        if (event.getTarget().getEntityId() == target) {
            dealHit();
        } else if (event.getTarget() == mc.thePlayer) {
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