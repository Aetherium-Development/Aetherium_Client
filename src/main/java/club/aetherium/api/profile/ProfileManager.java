package club.aetherium.api.profile;


import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.*;
import club.aetherium.api.theme.PrimaryTheme;
import club.aetherium.client.AetheriumClient;
import com.google.gson.*;
import lombok.Getter;

import java.awt.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;

/**
 * Manages profiles and their configurations for Aetherium Client.
 *
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Getter
public final class ProfileManager {
    public static final Gson PRETTY_GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Map<String, Profile> loadedProfiles = new HashMap<>();

    private Profile activeProfile;

    private String activeProfileName;

    /**
     * Load a configuration profile by name.
     * @param name The name of the profile to load.
     */
    public void loadProfile(String name) {
        Profile profile = this.loadedProfiles.get(name.toLowerCase());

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
    public Profile createProfile(String name) {
        Profile profile = new Profile(name);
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

            JsonArray settingsArray = new JsonArray();
            for (Setting<?> setting : AetheriumClient.getInstance().getSettings().getSettings().values()) {
                JsonObject settingObject = new JsonObject();
                settingObject.addProperty("name", setting.getName());

                if (setting instanceof FloatSetting) {
                    settingObject.addProperty("value", (Number) setting.getValue());
                } else if (setting instanceof ColorSetting) {
                    boolean chroma = ((ColorSetting) setting).isChroma();
                    settingObject.addProperty("chroma", chroma);

                    ((ColorSetting) setting).setChroma(false);
                    settingObject.addProperty("value", ((ColorSetting)setting).getValue().getRGB());
                    settingObject.addProperty("alpha", ((ColorSetting)setting).getAlpha());
                    ((ColorSetting) setting).setChroma(chroma);
                } else if (setting instanceof BooleanSetting) {
                    settingObject.addProperty("value", (Boolean) setting.getValue());
                } else if(setting instanceof KeybindSetting) {
                    settingObject.addProperty("value", ((KeybindSetting) setting).getValue());
                } else if(setting instanceof ModeSetting) {
                    settingObject.addProperty("value", ((ModeSetting) setting).getValue());
                }

                settingsArray.add(settingObject);
            }
            object.add("options", settingsArray);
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
        File dir = new File(System.getProperty("user.home"), ".aetherium/settings");
        if (!dir.exists()) {
            dir.mkdirs();
            return;
        }

        File settingsFile = new File(dir, "settings.json");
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

                JsonArray settingsArray = object.get("options").getAsJsonArray();
                for (JsonElement settingElement : settingsArray) {
                    JsonObject settingObject = settingElement.getAsJsonObject();
                    String settingName = settingObject.get("name").getAsString();
                    Setting<?> setting = AetheriumClient.getInstance().getSettings().getSettings().get(settingName);

                    if (setting == null) {
                        continue;
                    }

                    JsonElement value = settingObject.get("value");

                    if (value == null || value.isJsonNull()) {
                        continue;
                    }

                    if (setting instanceof FloatSetting) {
                        ((FloatSetting) setting).setValue(value.getAsFloat());
                    } else if (setting instanceof ColorSetting) {
                        ((ColorSetting) setting).setValue(new Color(value.getAsInt(), true));

                        JsonElement chromaElement = settingObject.get("chroma");
                        JsonElement ap = settingObject.get("alpha");

                        if (chromaElement != null && !chromaElement.isJsonNull()) {
                            ((ColorSetting) setting).setChroma(chromaElement.getAsBoolean());
                        }

                        if (ap != null && !ap.isJsonNull()) {
                            ((ColorSetting) setting).setAlpha(settingObject.get("alpha").getAsInt());
                        }
                    } else if (setting instanceof BooleanSetting) {
                        ((BooleanSetting) setting).setValue(value.getAsBoolean());
                    }else if (setting instanceof KeybindSetting) {
                        ((KeybindSetting) setting).setValue(value.getAsInt());
                    } else if (setting instanceof ModeSetting) {
                        ((ModeSetting) setting).setValue(value.getAsString());
                    }
                }


                AetheriumClient.getInstance().getThemeManager().setAccentTheme(AetheriumClient.getInstance().getThemeManager().getAccents().get(object.get("accent-theme").getAsString()));
                AetheriumClient.getInstance().getThemeManager().setPrimaryTheme(PrimaryTheme.valueOf(object.get("primary-theme").getAsString()));
            } catch (IOException e) {
                throw new RuntimeException("Error reading settings.json", e);
            } catch (JsonParseException | IllegalStateException e) {
                settingsFile.delete();
                throw new RuntimeException("Error parsing settings.json... Resetting.", e);
            }
        }

        for (File file : Objects.requireNonNull(new File(dir, "profiles").listFiles())) {
            if (!file.getName().endsWith(".json")) {
                continue;
            }

            String name = file.getName().replace(".json", "");
            if (name.equalsIgnoreCase("settings")) {
                continue;
            }

            Profile profile = new Profile(name);

            this.loadedProfiles.put(name.toLowerCase(), profile);

            if (name.equalsIgnoreCase(this.activeProfileName)) {
                this.activeProfile = profile;

                profile.load();
            }
        }

        this.saveSettings();
    }
}
