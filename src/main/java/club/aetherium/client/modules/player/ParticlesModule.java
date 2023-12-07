package club.aetherium.client.modules.player;

import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.client.events.EventPlayer;
import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.FloatSetting;
import com.google.common.eventbus.Subscribe;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.util.EnumParticleTypes;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Particles", description = "Allows you to customize your particles", category = ModuleCategory.PLAYER, hud = false)
public class ParticlesModule extends Module {
    @Override
    public void init() {
        addSetting(new FloatSetting("Multiplier", 10f, 0f, 100f));
        addSetting(new BooleanSetting("Always sharpness", false));
    }

    @Subscribe
    public void onAttack(EventPlayer.Attack event) {
        if (isEnabled()) {
            EntityPlayer player = mc.thePlayer;

            if (!(event.getTarget() instanceof EntityLivingBase)) {
                return;
            }

            boolean critParticle = player.fallDistance > 0.0F && !player.onGround && !player.isOnLadder() && !player.isInWater() && !player.isPotionActive(Potion.blindness) && player.ridingEntity == null;

            if (critParticle) {
                for (int i = 0; i < getFloatSetting("Multiplier").getValue() - 1; i++) {
                    mc.effectRenderer.emitParticleAtEntity(event.getTarget(), EnumParticleTypes.CRIT);
                }
            }

            boolean usuallySharpness = EnchantmentHelper.getModifierForCreature(player.getHeldItem(), ((EntityLivingBase) event.getTarget()).getCreatureAttribute()) > 0;

            if (getBooleanSetting("Always sharpness").getValue() || usuallySharpness) {
                for (int i = 0; i < (usuallySharpness ? getFloatSetting("Multiplier").getValue() - 1 : getFloatSetting("Multiplier").getValue()); i++) {
                    mc.effectRenderer.emitParticleAtEntity(event.getTarget(), EnumParticleTypes.CRIT);
                }
            }
        }
    }
}