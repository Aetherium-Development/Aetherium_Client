package club.aetherium.client.mixin.client.settings;

import java.util.List;

import net.minecraft.client.settings.KeyBinding;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;


/**
 * @author refactoring
 */
@Mixin(KeyBinding.class)
public interface KeyBindingAccessor {
    @Accessor
    static List<KeyBinding> getKeybindArray() {
        throw new UnsupportedOperationException("Mixin failed to inject!");
    }
}