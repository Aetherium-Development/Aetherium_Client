package club.aetherium.client.mixin.impl;

import club.aetherium.client.AetheriumClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

/**
 * @author thepython
 * @date 03-11-2023
 * @project Aetherium_Client
 */
@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @Shadow private float prevEquippedProgress;
    @Shadow private float equippedProgress;
    @Shadow @Final private Minecraft mc;

    @Shadow protected abstract void func_178101_a(float angle, float p_178101_2_);

    @Shadow protected abstract void func_178109_a(AbstractClientPlayer clientPlayer);

    @Shadow protected abstract void func_178110_a(EntityPlayerSP entityplayerspIn, float partialTicks);

    @Shadow private ItemStack itemToRender;

    @Shadow protected abstract void renderItemMap(AbstractClientPlayer clientPlayer, float p_178097_2_, float p_178097_3_, float p_178097_4_);

    @Shadow protected abstract void transformFirstPersonItem(float equipProgress, float swingProgress);

    @Shadow protected abstract void func_178104_a(AbstractClientPlayer clientPlayer, float p_178104_2_);

    @Shadow protected abstract void func_178103_d();

    @Shadow protected abstract void func_178098_a(float p_178098_1_, AbstractClientPlayer clientPlayer);

    @Shadow protected abstract void func_178105_d(float p_178105_1_);

    @Shadow public abstract void renderItem(EntityLivingBase entityIn, ItemStack heldStack, ItemCameraTransforms.TransformType transform);

    @Shadow protected abstract void func_178095_a(AbstractClientPlayer clientPlayer, float p_178095_2_, float p_178095_3_);

    /**
     * @author thepython
     * @reason for 1.7 animations module
     */
    @Overwrite
    public void renderItemInFirstPerson(float partialTicks) {
        float f = 1.0F - (this.prevEquippedProgress + (this.equippedProgress - this.prevEquippedProgress) * partialTicks);
        AbstractClientPlayer abstractclientplayer = this.mc.thePlayer;
        float f1 = abstractclientplayer.getSwingProgress(partialTicks);
        float f2 = abstractclientplayer.prevRotationPitch + (abstractclientplayer.rotationPitch - abstractclientplayer.prevRotationPitch) * partialTicks;
        float f3 = abstractclientplayer.prevRotationYaw + (abstractclientplayer.rotationYaw - abstractclientplayer.prevRotationYaw) * partialTicks;
        this.func_178101_a(f2, f3);
        this.func_178109_a(abstractclientplayer);
        this.func_178110_a((EntityPlayerSP) abstractclientplayer, partialTicks);
        GlStateManager.enableRescaleNormal();
        GlStateManager.pushMatrix();

        if (this.itemToRender != null) {
            if (this.itemToRender.getItem() == Items.filled_map) {
                this.renderItemMap(abstractclientplayer, f2, f, f1);
            } else if (abstractclientplayer.getItemInUseCount() > 0) {
                EnumAction enumaction = this.itemToRender.getItemUseAction();

                switch (enumaction) {
                    case NONE:
                        this.transformFirstPersonItem(f, 0.0F);
                        break;
                    case EAT:
                    case DRINK:
                        this.func_178104_a(abstractclientplayer, partialTicks);
                        if(AetheriumClient.getInstance().getModuleManager().getModule("1.7 Animations").isEnabled()){
                            this.transformFirstPersonItem(0.2f, f1);
                        } else {
                            this.transformFirstPersonItem(f, 0.0F);
                        }
                        break;
                    case BLOCK:
                        if(AetheriumClient.getInstance().getModuleManager().getModule("1.7 Animations").isEnabled()){
                            this.transformFirstPersonItem(0.2f, f1);
                            func_178103_d();
                            GlStateManager.translate(-0.5F, 0.2F, 0.0F);
                        }else {
                            this.transformFirstPersonItem(f, 0.0F);
                            this.func_178103_d();
                        }
                        break;
                    case BOW:
                        if(AetheriumClient.getInstance().getModuleManager().getModule("1.7 Animations").isEnabled()){
                            this.transformFirstPersonItem(0.2f, f1);
                        } else {
                            this.transformFirstPersonItem(f, 0.0F);
                        }
                        this.func_178098_a(partialTicks, abstractclientplayer);
                }
            } else {
                this.func_178105_d(f1);
                this.transformFirstPersonItem(f, f1);
            }

            this.renderItem(abstractclientplayer, this.itemToRender, ItemCameraTransforms.TransformType.FIRST_PERSON);
        } else if (!abstractclientplayer.isInvisible()) {
            this.func_178095_a(abstractclientplayer, f, f1);
        }

        GlStateManager.popMatrix();
        GlStateManager.disableRescaleNormal();
        RenderHelper.disableStandardItemLighting();
    }
}
