package club.aetherium.client.mixin.client.entity;

import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
@Mixin(EntityLivingBase.class)
public interface IEntityLivingBaseMixin {
    @Invoker("getArmSwingAnimationEnd")
    public int accessArmSwingAnimationEnd();
}