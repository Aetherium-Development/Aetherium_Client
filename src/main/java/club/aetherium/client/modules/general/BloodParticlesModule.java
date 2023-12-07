package club.aetherium.client.modules.general;

import club.aetherium.client.events.EventPlayer;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.client.events.EventTick;
import com.google.common.eventbus.Subscribe;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumParticleTypes;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Blood Particles", description = "Render blood particles when you hit someone.", category = ModuleCategory.GENERAL, hud = false)
public class BloodParticlesModule extends Module {
    private EntityLivingBase target;

    @Override
    public void init() {
        this.addSetting(new BooleanSetting("Blood Particles", true));
        this.addSetting(new FloatSetting("Multiplier", 2f, 1, 30));
    }


    @Subscribe
    public void tick(EventTick eventTick) {
        if(mc.objectMouseOver != null && mc.objectMouseOver.entityHit != null) {
            if(mc.objectMouseOver.entityHit instanceof EntityLivingBase) {
                target = (EntityLivingBase) mc.objectMouseOver.entityHit;
            }
        }
    }

    @Subscribe
    public void attackEvent(EventPlayer.Attack event) {
        if(this.getBooleanSetting("Blood Particles").getValue()) {
            for (int i = 0; i < getFloatSetting("Multiplier").getValue(); i++) {
                mc.theWorld.spawnParticle(EnumParticleTypes.BLOCK_CRACK, target.posX, target.posY + target.height - 0.75, target.posZ, 0, 0, 0, Block.getStateId(Blocks.redstone_block.getDefaultState()));
            }
        }
    }
}