package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

/**
 * @author refactoring
 * @date 19-11-2023
 * @project AetheriumFB
 */
@ModuleMetadata(name = "Arrow Counter", description = "Displays the amount of arrows in your inventory")
public class ArrowCounterModule extends Module {
    @Override
    public String getText() {
        int i = 0;

        for(ItemStack itemstack : this.mc.thePlayer.inventory.mainInventory) {
            if(itemstack != null && itemstack.getItem().equals(Items.arrow)) {
                i += itemstack.stackSize;
            }
        }

        return String.valueOf(i);
    }
}