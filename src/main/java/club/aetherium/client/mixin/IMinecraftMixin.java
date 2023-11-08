package club.aetherium.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
@Mixin(Minecraft.class)
public interface IMinecraftMixin {
    @Accessor("session")
    public void setSession(Session session);
}