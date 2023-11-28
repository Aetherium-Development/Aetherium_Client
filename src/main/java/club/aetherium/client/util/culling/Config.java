package club.aetherium.client.util.culling;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.player.EntityCullingModule;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Config {

    public int configVersion = 4;
    public boolean renderNametagsThroughWalls = true;
    public Set<String> blockEntityWhitelist = new HashSet<>(Arrays.asList("tile.beacon"));
    public int tracingDistance = AetheriumClient.getInstance().getModuleManager().getModule(EntityCullingModule.class).getFloatSetting("Tracing Distance").getValue().intValue();
    public boolean debugMode = false;
    public int sleepDelay = AetheriumClient.getInstance().getModuleManager().getModule(EntityCullingModule.class).getFloatSetting("Delay").getValue().intValue();
    public int hitboxLimit = AetheriumClient.getInstance().getModuleManager().getModule(EntityCullingModule.class).getFloatSetting("Hitbox Limit").getValue().intValue();
    public boolean skipMarkerArmorStands = true;
    
}
