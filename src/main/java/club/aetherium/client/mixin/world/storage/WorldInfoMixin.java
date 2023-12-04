package club.aetherium.client.mixin.world.storage;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.TimeChangerModule;
import net.minecraft.world.storage.WorldInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */

@Mixin(WorldInfo.class)
public class WorldInfoMixin {
    @Shadow
    private long worldTime;

    /**
     * @author refactoring
     * @reason Time Changer
     */
    @Overwrite
    public void setWorldTime(long time) {
        boolean toggle = AetheriumClient.getInstance().getModuleManager().getModule(TimeChangerModule.class).isEnabled();
        long customTime = (long) (float) AetheriumClient.getInstance().getModuleManager().getModule(TimeChangerModule.class).getFloatSetting("Time").getValue();
        this.worldTime = toggle ? customTime : time;
    }
}