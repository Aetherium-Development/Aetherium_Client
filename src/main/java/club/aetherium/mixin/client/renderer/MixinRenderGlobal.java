package club.aetherium.mixin.client.renderer;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.module.misc.ModuleNoHurtCamera;
import club.aetherium.client.module.misc.ModuleSelection;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderGlobal.class)
public abstract class MixinRenderGlobal {

    @Inject(method = "drawSelectionBox", at = @At("HEAD"), cancellable = true)
    private void aetheriumdrawSelectionBox$HEAD(EntityPlayer player, MovingObjectPosition movingObjectPositionIn, int execute, float partialTicks, CallbackInfo ci) {
        ModuleSelection ms = (ModuleSelection) Aetherium.moduleManager.getModule(ModuleSelection.class);
        if (ms == null) {
            return;
        }
        if(ms.state() && movingObjectPositionIn.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos pos = movingObjectPositionIn.getBlockPos();
            ms.drawCustomBox(new Vec3(pos.getX(),pos.getY(),pos.getZ()), partialTicks);
            ci.cancel();
        }
    }
}
