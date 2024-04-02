package club.aetherium.api.manager;

import club.aetherium.api.module.Module;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.general.*;
import club.aetherium.client.modules.hud.*;
import club.aetherium.client.modules.hud.crosshair.CrosshairModule;
import club.aetherium.client.modules.hud.minimap.MinimapModule;
import club.aetherium.client.modules.multiplayer.*;
import club.aetherium.client.modules.player.MenuBlurModule;
import club.aetherium.client.modules.player.*;
import club.aetherium.client.modules.player.screenshots.ScreenshotsModule;
import club.aetherium.client.modules.player.wings.WingsModule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Manages modules in the Aetherium Client.
 *
 * <p>This class is responsible for initializing, managing, and loading modules in the Aetherium Client.</p>
 *
 * @author refactoring
 * @since 30-10-2023
 * @project Aetherium_Client
 */
public class ModuleManager {
    private final HashMap<String, Module> moduleNameMap = new HashMap<>();
    private final HashMap<Class<? extends Module>, Module> moduleClassMap = new HashMap<>();

    /**
     * Constructs a new ModuleManager instance and initializes modules.
     */
    public ModuleManager() {
        initModules();

        AtomicInteger i = new AtomicInteger(1);

        System.out.println(moduleClassMap.size() + " modules found.");

        moduleClassMap.values().forEach(m -> {
            System.out.println(i + ". " + m.getName());
            AetheriumClient.getInstance().getEventManager().register(m);
            i.getAndIncrement();
        });

        Logger.info("[Module Manager] " + moduleClassMap.size() + " modules loaded!");
    }

    private void initModules() {
        // there's probably a better way to do this, but i'm too lazy to figure it out.

        addModule(new FPSModule());
        addModule(new PingModule());
        addModule(new MotionBlurModule());
        addModule(new FreelookModule());
        addModule(new CPSModule());
        addModule(new ClockModule());
        addModule(new CoordinatesModule());
        addModule(new MemoryModule());
        addModule(new DayCounterModule());
        addModule(new ReachDisplayModule());
        addModule(new ServerIPModule());
        addModule(new ToggleSprintModule());
        addModule(new ToggleSneakModule());
        addModule(new NoPumpkinModule());
        addModule(new SpotifyDisplayModule());
        addModule(new KeystrokesModule());
        addModule(new AutoGGModule());
        addModule(new SaturationLevelModule());
        addModule(new TimeChangerModule());
        addModule(new HitColorModule());
        addModule(new FullbrightModule());
        addModule(new BlockOutlineModule());
        addModule(new SpeedometerModule());
        addModule(new WindowedFullscreenModule());
        addModule(new AutoTipModule());
        addModule(new ArmorStatusModule());
        addModule(new HackOverlayModule());
        addModule(new OldAnimationsModule());
        addModule(new ChatModule());
        addModule(new AutoGLHFModule());
        addModule(new AutoFriendModule());
        addModule(new MentionModule());
        addModule(new ItemPhysicsModule());
        addModule(new EntityCullingModule());
        addModule(new HitDelayFixModule());
        addModule(new NoHurtCameraModule());
        addModule(new TNTTimerModule());
        addModule(new ZoomModule());
        addModule(new ParticlesModule());
        addModule(new ComboCounterModule());
        addModule(new BloodParticlesModule());
        addModule(new PackDisplayModule());
        addModule(new MinimalBobbingModule());
        addModule(new QuickplayModule());
        addModule(new ChunkBordersModule());
        addModule(new HitboxModule());
        addModule(new SnaplookModule());
        addModule(new ArrowCounterModule());
        addModule(new PotionCounterModule());
        addModule(new CrosshairModule());
        addModule(new ScreenshotsModule());
        addModule(new MenuBlurModule());
        addModule(new PlayTimeModule());
        addModule(new HorseStatusModule());
        addModule(new MLGHelperModule());
        addModule(new TargetHUDModule());
        addModule(new WingsModule());
        addModule(new FireOverlayModule());
        addModule(new MinimapModule());
        addModule(new DamageTintModule());
        addModule(new CompassModule());
        addModule(new BossbarModule());
        addModule(new PotionHudModule());


        // How to add modules
        // addModule(new ModuleName());
    }

    private void addModule(Module module) {
        moduleNameMap.put(module.getName(), module);
        moduleClassMap.put(module.getClass(), module);
    }

    /**
     * Retrieves a list of enabled modules.
     *
     * @return List of enabled modules.
     */
    public ArrayList<Module> getEnabledModules() {
        return moduleNameMap.values().stream().filter(Module::isEnabled).collect(Collectors.toCollection(ArrayList::new));
    }

    /**
     * Retrieves a list of all modules.
     *
     * @return List of all modules.
     */
    public ArrayList<Module> getModules() {
        return new ArrayList<>(moduleNameMap.values());
    }

    /**
     * Retrieves a module by its name.
     *
     * @param name The name of the module.
     * @return The module with the specified name, or null if not found.
     */
    public Module getModule(String name) {
        return moduleNameMap.get(name);
    }

    /**
     * Retrieves a module by its class.
     *
     * @param clazz The class of the module.
     * @param <T>   The type of the module.
     * @return The module with the specified class, or null if not found.
     */
    @SuppressWarnings("unchecked")
    public <T extends Module> T getModule(Class<T> clazz) {
        return (T) moduleClassMap.get(clazz);
    }
}
