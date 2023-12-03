package club.aetherium.client.modules.multiplayer;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.hypixel.api.HypixelAPI;
import net.hypixel.api.apache.ApacheHttpClient;
import org.apache.commons.lang3.RandomUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Level Head", description = "Renders a user's level on top of their head.", hud = false, category = MetaCategory.MULTIPLAYER)
public class LevelHeadModule extends Module {
    private final Map<UUID, String> levelCache = new HashMap<>();
    private HypixelAPI api;

    public LevelHeadModule() {
        api = new HypixelAPI(new ApacheHttpClient(UUID.fromString("246ae5ba-dd93-45cb-851a-cdc096b95419")));
    }

    public String getLevelHead(boolean isMainPlayer, String name, UUID id) {
//        System.out.println("Hit: " + id);

        if (id.version() != 4 || !(isEnabled())
                || (isMainPlayer)) {
            return null;
        }

        if (levelCache.containsKey(id)) {
            String result = levelCache.get(id);
            if (result.isEmpty()) {
                return null;
            }
            return result;
        } else if (api != null) {
            System.out.println("Hit: " + id);
            levelCache.put(id, "");

            api.getPlayerByUuid(id).whenCompleteAsync((response, error) -> {
                if (!response.isSuccess() || error != null) {
                    error.printStackTrace();
                    return;
                }

                if (response.getPlayer().exists()) {
                    levelCache.put(id, Integer.toString((int) response.getPlayer().getNetworkLevel()));
                    System.out.println((int) response.getPlayer().getNetworkLevel() + " GOT!!!!!!!!!!!!!!!!!\n\n\n");
                } else {
                    levelCache.put(id, Integer.toString(RandomUtils.nextInt(180, 300)));
                }
            });
        }
        return null;
    }
}
