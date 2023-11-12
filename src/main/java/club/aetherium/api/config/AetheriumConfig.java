package club.aetherium.api.config;

import club.aetherium.api.module.Module;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.client.AetheriumClient;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

import java.awt.*;
import java.io.*;
import java.util.logging.Logger;
import lombok.Data;

/**
 * A profile represents a configuration of modules and settings for a user.
 *
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Data
public final class AetheriumConfig {
    private final String name;
    private boolean enabled;

    /**
     * Load the profile from a JSON file.
     */
    public void load() {
        long startTime = System.currentTimeMillis();
        File file = new File(System.getProperty("user.home"), ".aetherium/profiles/" + this.name + ".json");
        if (!file.exists()) {
            throw new RuntimeException("AetheriumConfig file does not exist.");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            JsonArray array = new JsonParser().parse(reader).getAsJsonArray();

            for (JsonElement element : array) {
                JsonObject object = element.getAsJsonObject();
                String moduleName = object.get("name").getAsString();

                Module module = AetheriumClient.getInstance().getModuleManager().getModule(moduleName);

                if (module == null) {
                    continue;
                }

                module.setEnabled(object.get("enabled").getAsBoolean());

                module.getBounding().setX(object.get("x").getAsFloat());
                module.getBounding().setY(object.get("y").getAsFloat());

                JsonArray settingsArray = object.getAsJsonArray("settings");
                for (JsonElement settingElement : settingsArray) {
                    JsonObject settingObject = settingElement.getAsJsonObject();
                    String settingName = settingObject.get("name").getAsString();
                    Setting<?> setting = module.getSettingsMap().get(settingName);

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
                    }
                }
            }

            long endTime = System.currentTimeMillis();
            long elapsedTime = endTime - startTime;
            Logger.getGlobal().info("Loaded profile (" + this.name + ") in " + elapsedTime + " ms");
        } catch (IOException e) {
            throw new RuntimeException("Error loading profile (" + this.name + ")", e);
        } catch (JsonParseException e) {
            Logger.getGlobal().warning("Error loading profile (" + this.name + ") : " + e.getMessage());
        }
    }

    /**
     * Save the profile to a JSON file.
     */
    @SuppressWarnings("Duplicates")
    public void save() {
        JsonArray mods = new JsonArray();

        for (Module module : AetheriumClient.getInstance().getModuleManager().getModules()) {
            JsonObject moduleObject = new JsonObject();
            moduleObject.addProperty("name", module.getName());
            moduleObject.addProperty("x", module.getBounding().getX());
            moduleObject.addProperty("y", module.getBounding().getY());
            moduleObject.addProperty("enabled", module.isEnabled());

            JsonArray settingsArray = new JsonArray();
            for (Setting<?> setting : module.getSettingsMap().values()) {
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
                }

                settingsArray.add(settingObject);
            }
            moduleObject.add("settings", settingsArray);

            mods.add(moduleObject);
        }

        File file = new File(System.getProperty("user.home"), ".aetherium/profiles/" + this.name + ".json");

        if (!file.exists()) {
            file.getParentFile().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException("Error saving profile (" + this.name + ")", e);
            }
        }

        try (PrintWriter writer = new PrintWriter(file)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            writer.println(gson.toJson(mods));
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Error saving profile (" + this.name + ")", e);
        }
    }
}
