package club.aetherium.mixin.client.renderer.entity;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.module.misc.ModuleItemPhysics;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
@Mixin(RenderEntityItem.class)
public abstract class MixinRenderEntityItem extends Render<EntityItem> {
    protected MixinRenderEntityItem(RenderManager renderManager) {
        super(renderManager);
    }

    @Shadow
    protected abstract int func_177078_a(ItemStack stack);

    public int nonPhysics(EntityItem itemIn, double p_177077_2_, double p_177077_4_, double p_177077_6_, float p_177077_8_, IBakedModel p_177077_9_) {
        ItemStack itemstack = itemIn.getEntityItem();
        Item item = itemstack.getItem();
        if (item == null) {
            return 0;
        } else {
            boolean flag = p_177077_9_.isGui3d();
            int i = this.func_177078_a(itemstack);
            float f = 0.25F;
            float f1 = MathHelper.sin(((float)itemIn.getAge() + p_177077_8_) / 10.0F + itemIn.hoverStart) * 0.1F + 0.1F;
            float f2 = p_177077_9_.getItemCameraTransforms().getTransform(ItemCameraTransforms.TransformType.GROUND).scale.y;
            GlStateManager.translate((float)p_177077_2_, (float)p_177077_4_ + f1 + 0.25F * f2, (float)p_177077_6_);
            float f6;
            if (flag || this.renderManager.options != null) {
                f6 = (((float)itemIn.getAge() + p_177077_8_) / 20.0F + itemIn.hoverStart) * 57.295776F;
                GlStateManager.rotate(f6, 0.0F, 1.0F, 0.0F);
            }

            if (!flag) {
                f6 = -0.0F * (float)(i - 1) * 0.5F;
                float f4 = -0.0F * (float)(i - 1) * 0.5F;
                float f5 = -0.046875F * (float)(i - 1) * 0.5F;
                GlStateManager.translate(f6, f4, f5);
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            return i;
        }
    }

    /**
     * @author refac
     * @reason item physics
     */
    @Overwrite
    private int func_177077_a(EntityItem itemIn, double x, double y, double z, float partialTicks, IBakedModel model) {
        if(Aetherium.moduleManager.getModule(ModuleItemPhysics.class).state()) {
            ItemStack itemstack = itemIn.getEntityItem();
            Item item = itemstack.getItem();

            if (item == null) {
                return 0;
            } else {
                boolean flag = model.isGui3d();
                int i = this.func_177078_a(itemstack);
                float f = 0.25F;

                float f1 = -0.125f;
                if(!flag) f1 = -0.175f;

                float f2 = model.getItemCameraTransforms().getTransform(ItemCameraTransforms.TransformType.GROUND).scale.y;
                GlStateManager.translate((float)x, (float)y + f1 + 0.25F * f2, (float)z);

                if (!flag)
                {
                    float f6 = -0.0F * (float)(i - 1) * 0.5F;
                    float f4 = -0.0F * (float)(i - 1) * 0.5F;
                    float f5 = -0.046875F * (float)(i - 1) * 0.5F;

                    if(itemIn.onGround) GlStateManager.rotate(180, 0.0f, 1.0f, 1.0f);

                }

                int speed = 10;

                if(!itemIn.onGround) {
                    float rotAmount = ((itemIn.getAge() + partialTicks) * speed) % 360;
                    GlStateManager.rotate(rotAmount, 1f, 0f, 1f);
                }

                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                return i;
            }
        } else {
            return nonPhysics(itemIn, x, y, z, partialTicks, model);
        }
    }
}