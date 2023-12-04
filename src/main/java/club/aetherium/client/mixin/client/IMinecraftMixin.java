package club.aetherium.client.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.Session;
import net.minecraft.util.Timer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
@Mixin(Minecraft.class)
public interface IMinecraftMixin {
    @Accessor("session") @Mutable
    public void setSession(Session session);
    @Accessor("fullscreen")
    public void setFullscreen(boolean fullscreen);
    @Invoker("updateDisplayMode")
    public void updateDisplayModeMC();
    @Invoker("resize")
    public void resizeMC(int width, int height);
    @Invoker("updateFramebufferSize")
    public void updateFramebufferSizeMC();
    @Accessor("timer")
    Timer getTimer();
    @Accessor("mcDefaultResourcePack")
    DefaultResourcePack getMcDefaultResourcePack();
}