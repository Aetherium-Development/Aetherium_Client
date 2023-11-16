package club.aetherium.mixin.client.entity;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.MovementInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.Inject;

@Mixin(EntityPlayerSP.class)
public interface IMixinEntityPlayerSP {
    @Accessor("movementInput") @Mutable
    void aetherium$setMovementInput(MovementInput input);
}
