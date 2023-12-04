package club.aetherium.client;

import club.aetherium.api.account.AccountManager;
import club.aetherium.api.cosmetic.CosmeticsManager;
import club.aetherium.api.cosmetic.impl.CosmeticBandana;
import club.aetherium.api.cosmetic.impl.CosmeticBunnyEars;
import club.aetherium.api.cosmetic.impl.CosmeticBunnyHat;
import club.aetherium.api.cosmetic.loader.OBJLoader;
import club.aetherium.api.cosmetics.impl.CosmeticBandanna;
import club.aetherium.api.manager.ModuleManager;
import club.aetherium.api.notification.NotificationManager;
import club.aetherium.api.profile.ProfileManager;
import club.aetherium.api.setting.aether.AetherSettings;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ModeSetting;
import club.aetherium.api.theme.ThemeManager;
import club.aetherium.api.util.impl.discord.DiscordIPC;
import club.aetherium.api.util.impl.mc.ChatInjectHandler;
import club.aetherium.client.events.KeyPress;
import club.aetherium.client.events.Tick;
import club.aetherium.client.mixin.MinecraftMixin;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.ui.screen.clickgui.ClickGUI;
import club.aetherium.socket.Server;
import club.aetherium.socket.SocketConnection;
import club.aetherium.socket.packet.impl.client.TestPacket;
import com.google.common.eventbus.EventBus;
import com.google.common.eventbus.Subscribe;
import de.labystudio.spotifyapi.SpotifyAPI;
import de.labystudio.spotifyapi.SpotifyAPIFactory;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;
import org.lwjgl.nanovg.NanoVGGL2;
import org.lwjgl.opengl.Display;

import java.util.ArrayList;
import java.util.Date;

/**
 * @author refactoring
 * @date 01/11/2023
 */
@Getter public final class AetheriumClient {
    @Getter private static AetheriumClient instance;

    // Managers
    private ModuleManager moduleManager;
    private ThemeManager themeManager;
    private EventBus eventManager;
    private ProfileManager profileManager;
    private AccountManager accountManager;
    private NotificationManager notificationManager;
    private club.aetherium.api.cosmetics.CosmeticsManager cosmeticsManager;
    private Date startTime;
    private SpotifyAPI spotify = SpotifyAPIFactory.create();
    private OBJLoader objLoader;

    // Other
    private DiscordIPC discordIPC;
    @Setter private boolean hasSentNoServicesNotification = false;

    // Keybindings
    public static KeyBinding modMenu = new KeyBinding("Mod Menu", Keyboard.KEY_RSHIFT, "Aetherium Client");

    // Screens
    private ClickGUI clickGUI;

    private AetherSettings settings;

    private final SocketConnection connection = new SocketConnection(Server.LOCAL);

    /**
     * Starts the client.
     *
     * @see MinecraftMixin
     */
    @SneakyThrows
    public void start() {
        instance = this;

        objLoader = new OBJLoader();
        eventManager = new EventBus();
        settings = new AetherSettings();
        eventManager.register(instance);
        eventManager.register(new ChatInjectHandler());
        startTime = new Date();

        ArrayList<String> opt = new ArrayList<>();
        opt.add("Gradient");
        opt.add("Vanilla");
        settings.addSetting(new ModeSetting("Mods Design", "Gradient", opt));
        settings.addSetting(new BooleanSetting("Better GUI", true));
        settings.addSetting(new BooleanSetting("Show own nametag", true));
        settings.addSetting(new BooleanSetting("Don't render armor stands", false));
        settings.addSetting(new BooleanSetting("Don't render invisible players", true));
        settings.addSetting(new BooleanSetting("Disable Skulls", false));
        settings.addSetting(new BooleanSetting("Downscale Textures", false));

        Display.setTitle("Aetherium Client v" + this.getVersion());

        Logger.info("Starting up....");
        NanoVGHelper.getInstance().create(NanoVGGL2.NVG_ANTIALIAS | NanoVGGL2.NVG_STENCIL_STROKES | NanoVGGL2.NVG_DEBUG);

        this.cosmeticsManager = new club.aetherium.api.cosmetics.CosmeticsManager();
        this.cosmeticsManager.register(new CosmeticBandanna());


        try {
            Logger.info("Connecting to Services");
            this.connection.connect();
            this.connection.sendPacket(new TestPacket("this is a test!"));
        }
        catch(Exception e){
            Logger.info("Connection failed: " + e.getMessage());
        }

        // define all the shit
        Logger.info("Loading Themes");
        this.themeManager = new ThemeManager();
        Logger.info("Loading Modules");
        this.moduleManager = new ModuleManager();
        Logger.info("Loading UI");
        this.clickGUI = new ClickGUI();
        Logger.info("Loading Profiles");
        this.profileManager = new ProfileManager();
        Logger.info("Creating IPC");
        this.discordIPC = new DiscordIPC();
        Logger.info("Loading Accounts");
        this.accountManager = new AccountManager();
        Logger.info("Loading Notifications");
        this.notificationManager = new NotificationManager();

        Logger.info("Applying configurations");
        profileManager.load();

        Logger.info("Starting threads");
        new Thread(new Runnable() {
            @Override
            public void run() {
                DiscordIPC.connect();
            }
        }, "IPC Thread").start();

        Logger.info("Registering events");
        eventManager.register(this.moduleManager);
        eventManager.register(this.themeManager);

        // register keybindings
//        KeyBindingRegistry.register(this.perspective);

        Logger.info("Adding shutdown hooks");
        Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
            @Override
            public void run() {
                profileManager.saveConfig();
                accountManager.save();
            }
        }));
    }

    @Subscribe
    public void onTick(Tick tick) {
        int k = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();

        if (Keyboard.getEventKeyState()) {
            eventManager.post(new KeyPress(k));
        }

        if(modMenu.isPressed()) {
            Minecraft.getMinecraft().displayGuiScreen(this.clickGUI);
        }
    }

    /**
     * Called when the client is shutting down.
     *
     * @see MinecraftMixin
     */
    public void stop() {
        Logger.info("Shutting down...");
    }


    /**
     * Returns the client version.
     *
     * @return The version
     */
    public static String getVersion() {
        return "2023.3";
    }

    /**
     * Returns the client version hash.
     *
     * @return The version hash
     */
    public static String getVersionHash() {
        return String.valueOf(getVersion().hashCode());
    }
}
