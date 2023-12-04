package club.aetherium.client.mixin.client.renderer;

import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.GLRenderUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.BlockOutlineModule;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.Set;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project Aetherium Client
 */
@Mixin(RenderGlobal.class)
public class RenderGlobalMixin {
    private WorldClient theWorld = Minecraft.getMinecraft().theWorld;
    private BlockOutlineModule blockOutlineModule;
    private SimpleAnimation animationX = new SimpleAnimation(0);
    private SimpleAnimation animationY = new SimpleAnimation(0);
    private SimpleAnimation animationZ = new SimpleAnimation(0);
    private float bX, bY, bZ;

    @Inject(method = "drawSelectionBox", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GlStateManager;color(FFFF)V", shift = At.Shift.AFTER))
    private void drawSelectionBox(EntityPlayer player, MovingObjectPosition movingObjectPositionIn, int execute, float partialTicks, CallbackInfo ci) {
        blockOutlineModule = AetheriumClient.getInstance().getModuleManager().getModule(BlockOutlineModule.class);
        if (blockOutlineModule.isEnabled() && blockOutlineModule.getBooleanSetting("Outline").getValue()) {
            ColorUtil.setGLColor(blockOutlineModule.getColorSetting("Outline Color").getValue());
        }
    }

    @ModifyArg(method = "drawSelectionBox", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glLineWidth(F)V", remap = false))
    private float getLineWidth(float lineWidth) {
        blockOutlineModule = AetheriumClient.getInstance().getModuleManager().getModule(BlockOutlineModule.class);
        return (blockOutlineModule.isEnabled()
                && blockOutlineModule.getBooleanSetting("Outline").getValue() ? blockOutlineModule.getFloatSetting("Width").getValue() : lineWidth);
    }

    @Inject(method = "drawSelectionBox", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderGlobal;drawSelectionBoundingBox(Lnet/minecraft/util/AxisAlignedBB;)V", shift = At.Shift.AFTER))
    private void drawSelectionBoxFill(EntityPlayer player, MovingObjectPosition movingObjectPositionIn, int p_72731_3_, float partialTicks, CallbackInfo ci) {
        if(theWorld != null) {
            blockOutlineModule = AetheriumClient.getInstance().getModuleManager().getModule(BlockOutlineModule.class);

            if (blockOutlineModule.isEnabled() && blockOutlineModule.getBooleanSetting("Fill").getValue()) {
                ColorUtil.setGLColor((blockOutlineModule.getColorSetting("Fill Color").getValue()));

                double x = player.lastTickPosX + (player.posX - player.lastTickPosX) * (double)partialTicks;
                double y = player.lastTickPosY + (player.posY - player.lastTickPosY) * (double)partialTicks;
                double z = player.lastTickPosZ + (player.posZ - player.lastTickPosZ) * (double)partialTicks;

                BlockPos blockPos = movingObjectPositionIn.getBlockPos();
                GLRenderUtil.drawFilledRect(this.theWorld.getBlockState(blockPos).getBlock().getSelectedBoundingBox(this.theWorld, blockPos).expand(0.0020000000949949026, 0.0020000000949949026, 0.0020000000949949026).offset(-x, -y, -z));
            }
        }
    }

    @Inject(method = "drawSelectionBox", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GlStateManager;depthMask(Z)V", ordinal = 0, shift = At.Shift.AFTER))
    private void disableDepth(EntityPlayer player, MovingObjectPosition movingObjectPositionIn, int execute, float partialTicks, CallbackInfo ci) {
        blockOutlineModule = AetheriumClient.getInstance().getModuleManager().getModule(BlockOutlineModule.class);
        if (blockOutlineModule.isEnabled()) {
            GlStateManager.disableDepth();
        }
    }

    @Inject(method = "drawSelectionBox", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/GlStateManager;depthMask(Z)V", ordinal = 1))
    private void enableDepth(EntityPlayer player, MovingObjectPosition movingObjectPositionIn, int execute, float partialTicks, CallbackInfo ci) {
        blockOutlineModule = AetheriumClient.getInstance().getModuleManager().getModule(BlockOutlineModule.class);
        if (blockOutlineModule.isEnabled()) {
            GlStateManager.enableDepth();
        }
    }
}