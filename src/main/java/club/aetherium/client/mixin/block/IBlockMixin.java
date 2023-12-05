package club.aetherium.client.mixin.block;

import net.minecraft.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * @author refactoring
 */
@Mixin(Block.class)
public interface IBlockMixin {
    @Invoker("setLightOpacity")
    public Block _setLightOpacity(int opacity);
}
