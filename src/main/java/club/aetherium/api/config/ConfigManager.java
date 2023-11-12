package club.aetherium.api.config;

import club.aetherium.api.theme.PrimaryTheme;
import club.aetherium.client.AetheriumClient;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;
import lombok.Getter;

/**
 * Manages profiles and their configurations for Aetherium Client.
 *
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Getter
public final class ConfigManager {
    public static final Gson PRETTY_GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Map<String, AetheriumConfig> loadedProfiles = new HashMap<>();

    private AetheriumConfig activeProfile;

    private String activeProfileName;

    /**
     * Load a configuration profile by name.
     * @param name The name of the profile to load.
     */
    public void loadProfile(String name) {
        AetheriumConfig profile = this.loadedProfiles.get(name.toLowerCase());
        if (profile == null) {
            Logger.getGlobal().severe("Invalid profile supplied when loading profile (" + name + ")");
            return;
        }

        profile.load();

        this.activeProfileName = profile.getName();
        this.activeProfile = profile;

        this.saveSettings();

        Logger.getGlobal().info("Loaded profile " + profile.getName());
    }

    /**
     * Create a new configuration profile by name.
     * @param name The name of the new profile.
     * @return The newly created profile.
     */
    public AetheriumConfig createProfile(String name) {
        AetheriumConfig profile = new AetheriumConfig(name);
        profile.save();

        this.activeProfileName = profile.getName();
        this.activeProfile = profile;

        this.saveSettings();

        return this.loadedProfiles.put(name.toLowerCase(), profile);
    }

    /**
     * Save the settings to a JSON file.
     */
    public void saveSettings() {
        File dir = new File(System.getProperty("user.home"), ".aetherium"  + File.separator + "settings");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File settingsFile = new File(dir, "settings.json");
        if (!settingsFile.exists()) {
            try {
                settingsFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException("Error creating settings.json");
            }
        }

        try (PrintWriter writer = new PrintWriter(settingsFile)) {
            JsonObject object = new JsonObject();
            if (this.activeProfile != null) {
                object.addProperty("selected", this.activeProfile.getName());
            } else {
                object.addProperty("selected", "default");
            }
            object.addProperty("accent-theme", AetheriumClient.getInstance().getThemeManager().getAccentTheme().getName());
            object.addProperty("primary-theme", AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().name());
            writer.println(PRETTY_GSON.toJson(object));
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Error writing settings.json", e);
        }
    }

    /**
     * Save the active configuration profile.
     */
    public void saveConfig() {
        if (this.activeProfile != null) {
            this.activeProfile.save();
            this.saveSettings();
        } else {
            this.createProfile("default");
        }
    }

    /**
     * Load existing profiles and their configurations.
     */
    public void load() {
        File dir = new File(System.getProperty("user.home"), ".aetherium/profiles");
        if (!dir.exists()) {
            dir.mkdirs();
            return;
        }

        File settingsFile = new File(dir.getParentFile(), "settings.json");
        if (!settingsFile.exists()) {
            try {
                settingsFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException("Error creating settings.json", e);
            }
        } else {
            try (BufferedReader reader = new BufferedReader(new FileReader(settingsFile))) {
                JsonObject object = new JsonParser().parse(reader).getAsJsonObject();
                this.activeProfileName = object.get("selected").getAsString();

                AetheriumClient.getInstance().getThemeManager().setAccentTheme(AetheriumClient.getInstance().getThemeManager().getAccents().get(object.get("accent-theme").getAsString()));
                AetheriumClient.getInstance().getThemeManager().setPrimaryTheme(PrimaryTheme.valueOf(object.get("primary-theme").getAsString()));
            } catch (IOException e) {
                throw new RuntimeException("Error reading settings.json", e);
            } catch (JsonParseException | IllegalStateException e) {
                settingsFile.delete();
                throw new RuntimeException("Error parsing settings.json... Resetting.", e);
            }
        }

        for (File file : Objects.requireNonNull(dir.listFiles())) {
            if (!file.getName().endsWith(".json")) {
                continue;
            }

            String name = file.getName().replace(".json", "");
            if (name.equalsIgnoreCase("settings")) {
                continue;
            }

            AetheriumConfig profile = new AetheriumConfig(name);
            this.loadedProfiles.put(name.toLowerCase(), profile);

            if (name.equalsIgnoreCase(this.activeProfileName)) {
                this.activeProfile = profile;
                profile.load();
            }
        }

        this.saveSettings();
    }
}
