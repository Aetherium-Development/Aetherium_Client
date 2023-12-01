package club.aetherium.client.mixin;

import club.aetherium.api.cosmetic.CosmeticsHandler;
import club.aetherium.api.cosmetic.CosmeticsManager;
import club.aetherium.client.modules.player.wings.ModelWing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * @author refactoring
 */
@Mixin(ModelPlayer.class)
public class ModelPlayerMixin extends ModelBiped {
    private ModelWing wing = new ModelWing();

    @Inject(method = "render", at = @At("RETURN"))
    public void render(Entity entityIn, float entityIn1, float p_78088_2_, float p_78088_3_, float p_78088_4_, float p_78088_5_, float p_78088_6_, CallbackInfo ci) {
        if(entityIn.equals(Minecraft.getMinecraft().thePlayer)) {
            wing.renderWing((AbstractClientPlayer) entityIn);
        }

        if (entityIn.getName().equals("refactoring")) {
            for (CosmeticsHandler handler : CosmeticsManager.cosmetics) {
                if (handler.getType() == CosmeticsHandler.CosmeticsType.HAT) {
                    if(handler.canUserWearCosmetic((EntityPlayer) entityIn)) {
                        handler.render(entityIn, this.bipedHead);
                        handler.render(entityIn, this.bipedHead, p_78088_2_);
                    }
                } else if (handler.getType() == CosmeticsHandler.CosmeticsType.BODY) {
                    if(handler.canUserWearCosmetic((EntityPlayer) entityIn)) {
                        handler.render(entityIn, this.bipedBody);
                        handler.render(entityIn, this.bipedBody, p_78088_2_);
                    }
                }
            }
        }
    }
}
