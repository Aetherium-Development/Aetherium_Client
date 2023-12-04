package club.aetherium.client.mixin.client.model;

import club.aetherium.client.modules.player.OldAnimationsModule;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.swing.text.html.parser.Entity;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@Mixin(ModelBiped.class)
public class ModelBipedMixin {
    @Shadow
    public ModelRenderer bipedRightArm;

    @Inject(method = "setRotationAngles", at = @At(value = "FIELD", target = "Lnet/minecraft/client/model/ModelRenderer;rotateAngleY:F", ordinal = 6, shift = At.Shift.AFTER))
    private void setRotationAngleY(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, net.minecraft.entity.Entity entityIn, CallbackInfo ci) {
        this.bipedRightArm.rotateAngleY = (OldAnimationsModule.instance.block.getValue() ? 0.0f : -0.5235988f);
    }
}