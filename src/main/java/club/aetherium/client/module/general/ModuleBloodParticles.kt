package club.aetherium.client.module.general;

import club.aetherium.api.module.AbstractModule;
import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.api.setting.type.BooleanSetting;
import club.aetherium.api.setting.type.FloatSetting;
import club.aetherium.client.event.EventAttack;
import io.github.nevalackin.radbus.Listen;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumParticleTypes;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@IMetadata(key = "bloodparticles", category = IMetadata.Category.GENERAL)
public class ModuleBloodParticles extends AbstractModule {
    private final BooleanSetting enabled;
    private final FloatSetting multiplier;

    public ModuleBloodParticles() {
        super();
        this.enabled = addSetting(new BooleanSetting(true, "renderparticles"));
        this.multiplier = addSetting(new FloatSetting(5.0f, 1.0f, 20.0f, "multiplier"));
    }

    @Listen
    public void onAttack(EventAttack event) {
        if(!state()) return;

        if(enabled.getValue()) {
            for (int i = 0; i < ((FloatSetting)getSettings().get("Multiplier")).getValue(); i++) {
                mc.theWorld.spawnParticle(EnumParticleTypes.BLOCK_CRACK, event.getTarget().posX, event.getTarget().posY + event.getTarget().height - 0.75, event.getTarget().posZ, 0, 0, 0, Block.getStateId(Blocks.redstone_block.getDefaultState()));
            }
        }
    }
}