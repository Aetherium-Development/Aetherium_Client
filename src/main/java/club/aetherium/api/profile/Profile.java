package club.aetherium.api.profile;

import club.aetherium.api.module.Module;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.*;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.AetheriumClient;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import lombok.Getter;
import lombok.SneakyThrows;
import org.apache.commons.io.FileUtils;

import java.awt.*;
import java.io.File;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@Getter
public class Profile {
    private final File file;
    private final String name;

    public Profile(String name) {
        this.name = name;
        file = new File(new File(new File(new File(System.getProperty("user.home"), "AppData"), "Roaming"), ".aetherium"), "settings/profiles/" + name + ".json");

        file.getParentFile().mkDirs();
    }

    @SneakyThrows
    public void load() {
        try {
            if (!file.exists()) {
                file.createNewFile();
                save();
            }

            Gson gson = new Gson();

            JsonObject jsonObject = gson.fromJson(FileUtils.readFileToString(file), JsonObject.class);

            jsonObject.get("modules").getAsJsonArray().forEach(jsonElement -> {
                JsonObject jsonObj = jsonElement.getAsJsonObject();

                try {
                    Module m = AetheriumClient.getInstance().getModuleManager().getModule(jsonObj.get("name").getAsString());
                    m.setEnabled(jsonObj.get("enabled").getAsBoolean());

                    if (m.isHud()) {
                        m.getBoundedRectangle().setX(jsonObj.get("x").getAsFloat());
                        m.getBoundedRectangle().setY(jsonObj.get("y").getAsFloat());
                    }

                    jsonObj.get("settings").getAsJsonArray().forEach(jsonElement2 -> {
                        JsonObject jsonElement3 = jsonElement2.getAsJsonObject();
                        Setting s = m.getSettingsMap().get(jsonElement3.get("name").getAsString());

                        if (s instanceof BooleanSetting) {
                            ((BooleanSetting) s).setValue(jsonElement3.get("value").getAsBoolean());
                        } else if (s instanceof ColorSetting) {
                            ((ColorSetting) s).setValue(new Color(jsonElement3.get("value").getAsInt()));
                            ((ColorSetting) s).setAlpha(jsonElement3.get("alpha").getAsInt());
                        } else if (s instanceof FloatSetting) {
                            ((FloatSetting) s).setValue(jsonElement3.get("value").getAsFloat());
                        } else if (s instanceof KeybindSetting) {
                            ((KeybindSetting) s).setValue(jsonElement3.get("value").getAsInt());
                        } else if (s instanceof ModeSetting) {
                            ((ModeSetting) s).setValue(jsonElement3.get("value").getAsString());
                        } else if (s instanceof CellSetting) {
                            s.setValue(loadBooleanArrayFromJsonObject(jsonElement3.get("value").getAsJsonArray()));
                        }
                    });
                } catch (Exception e) {
                    Logger.info("Failed to apply configuration: " + e.getMessage());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static JsonArray convertBooleanArrayToJsonObject(boolean[][] booleanArray) {
        JsonArray outerArray = new JsonArray();
        for (boolean[] innerArray : booleanArray) {
            JsonArray innerJsonArray = new JsonArray();
            for (boolean value : innerArray) {
                innerJsonArray.add(value);
            }
            outerArray.add(innerJsonArray);
        }

        return outerArray;
    }

    private static boolean[][] loadBooleanArrayFromJsonObject(JsonArray outerArray) {
        int numRows = outerArray.size();
        boolean[][] loadedBooleanArray = new boolean[numRows][];

        for (int i = 0; i < numRows; i++) {
            JsonArray innerArray = outerArray.get(i).getAsJsonArray();
            int numCols = innerArray.size();
            loadedBooleanArray[i] = new boolean[numCols];

            for (int j = 0; j < numCols; j++) {
                loadedBooleanArray[i][j] = innerArray.get(j).getAsBoolean();
            }
        }

        return loadedBooleanArray;
    }

    @SneakyThrows
    public void save() {
        if(!file.exists()) {
            file.createNewFile();
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("configVersion", "1.0.0");

        JsonArray modules = new JsonArray();

        AetheriumClient.getInstance().getModuleManager().getModules().forEach(module -> {
            JsonObject modJson = new JsonObject();

            modJson.addProperty("name", module.getName());
            modJson.addProperty("enabled", module.isEnabled());

            if(module.isHud()) {
                modJson.addProperty("x", module.getBoundedRectangle().getX());
                modJson.addProperty("y", module.getBoundedRectangle().getY());
            }

            JsonArray settings = new JsonArray();

            module.getSettings().forEach(setting -> {
                JsonObject settingJson = new JsonObject();

                settingJson.addProperty("name", setting.getName());

                if(setting instanceof BooleanSetting) {
                    settingJson.addProperty("value", ((BooleanSetting) setting).getValue());
                } else if(setting instanceof ColorSetting) {
                    settingJson.addProperty("value", ((ColorSetting) setting).getValue().getRGB());
                    settingJson.addProperty("alpha", ((ColorSetting) setting).getAlpha());
                } else if(setting instanceof FloatSetting) {
                    settingJson.addProperty("value", ((FloatSetting) setting).getValue());
                } else if(setting instanceof KeybindSetting) {
                    settingJson.addProperty("value", ((KeybindSetting) setting).getValue());
                } else if(setting instanceof ModeSetting) {
                    settingJson.addProperty("value", ((ModeSetting) setting).getValue());
                } else if (setting instanceof CellSetting) {
                    settingJson.add("value", convertBooleanArrayToJsonObject(((CellSetting)setting).getValue()));
                }

                settings.add(settingJson);
            });

            modJson.add("settings", settings);
            modules.add(modJson);
        });

        jsonObject.add("modules", modules);

        String json = gson.toJson(jsonObject);
        FileUtils.writeStringToFile(file, json);
    }
}
