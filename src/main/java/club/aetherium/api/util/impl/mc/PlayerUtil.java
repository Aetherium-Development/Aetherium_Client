package club.aetherium.api.util.impl.mc;

import club.aetherium.api.util.Utility;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.MathHelper;

import java.util.Iterator;

/**
 * Utility to get information about the player.
 *
 * @author refactoring
 * @date 08-11-2023
 * @project Aetherium Client
 */
public class PlayerUtil implements Utility {
    /**
     * Calculate the player's speed.
     */
    public static float getSpeed() {
        double distTraveledLastTickX = mc.thePlayer.posX - mc.thePlayer.prevPosX;
        double distTraveledLastTickZ = mc.thePlayer.posZ - mc.thePlayer.prevPosZ;
        double currentSpeed = MathHelper.sqrt_double(distTraveledLastTickX * distTraveledLastTickX
                + distTraveledLastTickZ * distTraveledLastTickZ);

        return (float) (currentSpeed / 0.05);
    }

    /**
     * Count the number of healing potions in the player's inventory.
     */
    public static int countHealingPotions() {
        int count = 0;

        for (int i = 1; i < 45; ++i) {
            if (mc.thePlayer.inventoryContainer.getSlot(i).getHasStack()) {
                ItemStack is = mc.thePlayer.inventoryContainer.getSlot(i).getStack();
                Item item = is.getItem();

                if (item instanceof ItemPotion) {
                    if (((ItemPotion)item).getEffects(is) != null) {
                        for (PotionEffect o : ((ItemPotion)item).getEffects(is)) {
                            if (o.getPotionID() == Potion.heal.id) {
                                ++count;
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}