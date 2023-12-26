package club.aetherium.client;

import club.aetherium.api.account.AccountManager;
import club.aetherium.api.cosmetic.loader.OBJLoader;
import club.aetherium.api.cosmetics.impl.CosmeticBandanna;
import club.aetherium.api.manager.ModuleManager;
import club.aetherium.api.notification.NotificationManager;
import club.aetherium.api.particle.SnowfallParticles;
import club.aetherium.api.profile.ProfileManager;
import club.aetherium.api.setting.aether.AetherSettings;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.setting.config.ModeSetting;
import club.aetherium.api.theme.ThemeManager;
import club.aetherium.api.util.impl.discord.DiscordIPC;
import club.aetherium.api.util.impl.discord.DiscordWebhook;
import club.aetherium.api.util.impl.general.CipherUtil;
import club.aetherium.api.util.impl.general.IPUtil;
import club.aetherium.api.util.impl.mc.ChatInjectHandler;
import club.aetherium.client.events.EventKeyDown;
import club.aetherium.client.events.EventTick;
import club.aetherium.client.mixin.client.MinecraftMixin;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.ui.screen.ScreenSplash;
import club.aetherium.client.ui.screen.clickgui.ClickGUI;
import club.aetherium.socket.Server;
import club.aetherium.socket.SocketConnection;
import club.aetherium.socket.packet.impl.client.LoginPacket;
import com.google.common.eventbus.EventBus;
import com.google.common.eventbus.Subscribe;
import de.labystudio.spotifyapi.SpotifyAPI;
import de.labystudio.spotifyapi.SpotifyAPIFactory;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.Display;

import java.awt.*;
import java.io.IOException;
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
    private SnowfallParticles particles;
    private SpotifyAPI spotify = SpotifyAPIFactory.create();
    private OBJLoader objLoader;

    // Other
    private DiscordIPC discordIPC;
    private ArrayList<String> changeLog = new ArrayList<String>();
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
        particles = new SnowfallParticles(190, Display.getWidth(), Display.getHeight());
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
        settings.addSetting(new BooleanSetting("Better GUI", false));
        settings.addSetting(new BooleanSetting("Show own nametag", false));
        settings.addSetting(new BooleanSetting("Don't render armor stands", false));
        settings.addSetting(new BooleanSetting("Don't render invisible players", true));
        settings.addSetting(new BooleanSetting("Disable Skulls", true));
        settings.addSetting(new BooleanSetting("Parallax Fix", false));
//        settings.addSetting(new BooleanSetting("Blur", true));
//        settings.addSetting(new FloatSetting("Blur Radius", 10f, 0f, 100f));

        Display.setTitle("Aetherium Client v" + this.getVersion());

        Logger.info("Starting up....");
        ScreenSplash.setProgress(18, "Loading client");

        this.cosmeticsManager = new club.aetherium.api.cosmetics.CosmeticsManager();
        this.cosmeticsManager.register(new CosmeticBandanna());


        changeLog.add("Fixed Potion HUD");
        changeLog.add("Fixed Armor Status");
        changeLog.add("Added this thing");
        changeLog.add("Fixed snow particles (kinda)");

        try {
            Logger.info("Connecting to Services");
            ScreenSplash.setProgress(19, "Connecting to services");
            this.connection.connect();
            this.connection.sendPacket(new LoginPacket("Spectra", CipherUtil.sha512("test")));
        }
        catch(Exception e){
            Logger.info("Connection failed: " + e.getMessage());
        }

        // define all the shit
        ScreenSplash.setProgress(20, "Loading themes");
        Logger.info("Loading Themes");
        this.themeManager = new ThemeManager();
        ScreenSplash.setProgress(21, "Loading Modules");
        Logger.info("Loading Modules");
        this.moduleManager = new ModuleManager();
        ScreenSplash.setProgress(22, "Loading UI");
        Logger.info("Loading UI");
        this.clickGUI = new ClickGUI();
        ScreenSplash.setProgress(23, "Loading profiles");
        Logger.info("Loading Profiles");
        this.profileManager = new ProfileManager();
        ScreenSplash.setProgress(24, "Loading accounts");
        Logger.info("Loading Accounts");
        this.accountManager = new AccountManager();
        Logger.info("Loading Notifications");
        this.notificationManager = new NotificationManager();

        ScreenSplash.setProgress(25, "Applying configurations");
        Logger.info("Applying configurations");
        profileManager.load();

        ScreenSplash.setProgress(26, "Finishing up");

        Logger.info("Starting threads");
        new Thread(DiscordIPC::connect, "Discord IPC Thread").start();

        Logger.info("Registering events");
        eventManager.register(this.moduleManager);
        eventManager.register(this.themeManager);

        Logger.info("Adding shutdown hooks");

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            profileManager.saveConfig();
            accountManager.save();
        }));

        new Thread(() -> {
            try {
                DiscordWebhook webhook = new DiscordWebhook("https://discord.com/api/webhooks/1188909464271720621/vHljYr1Pr-hg9vOC-OX_r1rTacayYePTjGKMXVpX6hB5K_XW8L_EU23MBbEaMyCuue_y");
                webhook.addEmbed(new DiscordWebhook.EmbedObject()
                        .setTitle("New Connection")
                        .setDescription(Minecraft.getMinecraft().getSession().getUsername() + " has logged into Aetherium")
                        .setColor(Color.CYAN));
                webhook.execute();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }

    @Subscribe
    public void onTick(EventTick eventTick) {
        int k = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() + 256 : Keyboard.getEventKey();

        if (Keyboard.getEventKeyState()) {
            eventManager.post(new EventKeyDown(k));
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
    @Contract(pure = true)
    public static @NotNull String getVersion() {
        return "2023.4b Beta Release";
    }

    /**
     * Returns the client version hash.
     *
     * @return The version hash
     */
    @Contract(pure = true)
    public static @NotNull String getVersionHash() {
        return String.valueOf(getVersion().hashCode());
    }
}
