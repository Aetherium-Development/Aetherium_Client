package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.client.events.EventTick;
import club.aetherium.client.mixin.client.entity.IEntityLivingBaseMixin;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;

/**
 * 1.7 Animations Module
 *
 * @author thepython
 * @date 03-11-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "1.7 Animations", description = "Restores the old 1.7 animations", hud = false, category = ModuleCategory.PLAYER)
public class OldAnimationsModule extends Module {
    public BooleanSetting blockHit;
    public BooleanSetting eating;
    public BooleanSetting bow;
    public BooleanSetting build;
    public BooleanSetting rod;
    public BooleanSetting swing;
    public BooleanSetting block;
    public BooleanSetting damage;

    public static OldAnimationsModule instance;

    @Override
    public void init() {
        this.blockHit = new BooleanSetting("Blockhit Animation", true);
        this.eating = new BooleanSetting("Eating Animation", true);
        this.bow = new BooleanSetting("Bow Animation", true);
        this.build = new BooleanSetting("Build Animation", true);
        this.rod = new BooleanSetting("Rod Animation", true);
        this.swing = new BooleanSetting("Swing Animation", true);
        this.block = new BooleanSetting("Block Animation", true);
        this.damage = new BooleanSetting("Damage Animation", true);

        OldAnimationsModule.instance = this;
    }


    @Subscribe
    public void onTick(EventTick event) {
        if (mc.thePlayer != null && mc.thePlayer.capabilities.allowEdit && isEnabled() && mc.objectMouseOver != null && mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && mc.thePlayer != null && mc.gameSettings.keyBindAttack.isKeyDown() && mc.gameSettings.keyBindUseItem.isKeyDown() && mc.thePlayer.getItemInUseCount() > 0) {
            if ((!mc.thePlayer.isSwingInProgress || mc.thePlayer.swingProgressInt >= ((IEntityLivingBaseMixin) mc.thePlayer).accessArmSwingAnimationEnd() / 2 || mc.thePlayer.swingProgressInt < 0)) {
                mc.thePlayer.swingProgressInt = -1;
                mc.thePlayer.isSwingInProgress = true;
            }

            mc.effectRenderer.addBlockHitEffects(mc.objectMouseOver.getBlockPos(), mc.objectMouseOver.sideHit);
        }
    }

    public static void oldDrinking(ItemStack itemToRender, AbstractClientPlayer clientPlayer, float partialTicks) {
        float var14 = clientPlayer.getItemInUseCount() - partialTicks + 1.0F;
        float var15 = 1.0F - var14 / itemToRender.getMaxItemUseDuration();
        float var16 = 1.0F - var15;
        var16 = var16 * var16 * var16;
        var16 = var16 * var16 * var16;
        var16 = var16 * var16 * var16;
        var16 -= 0.05F;
        float var17 = 1.0F - var16;
        GlStateManager.translate(0.0F, MathHelper.abs(MathHelper.cos(var14 / 4F * (float) Math.PI) * 0.11F)
                * (float) ((double) var15 > 0.2D ? 1 : 0), 0.0F);
        GlStateManager.translate(var17 * 0.6F, -var17 * 0.5F, 0.0F);
        GlStateManager.rotate(var17 * 90.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var17 * 10.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(var17 * 30.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.translate(0, -0.0F, 0.06F);
        GlStateManager.rotate(-4F, 1, 0, 0);
    }

    public static void oldBlocking() {
        GlStateManager.scale(0.83F, 0.88F, 0.85F);
        GlStateManager.translate(-0.3F, 0.1F, 0.0F);
    }
}
