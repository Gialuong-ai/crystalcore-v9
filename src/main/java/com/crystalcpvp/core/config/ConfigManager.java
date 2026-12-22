package com.crystalcpvp.core.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.crystalcpvp.core.module.Module;
import com.crystalcpvp.core.module.ModuleManager;
import com.crystalcpvp.core.setting.BooleanSetting;
import com.crystalcpvp.core.setting.ModeSetting;
import com.crystalcpvp.core.setting.NumberSetting;
import com.crystalcpvp.core.setting.Setting;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Luu/doc trang thai module + setting dang JSON (Gson) vao .minecraft/crystal-cpvp/config.json. */
public final class ConfigManager {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path configFile;

    public ConfigManager(Path gameDir) {
        this.configFile = gameDir.resolve("crystal-cpvp").resolve("config.json");
    }

    public void save() {
        try {
            Files.createDirectories(configFile.getParent());

            JsonObject root = new JsonObject();
            JsonArray modulesJson = new JsonArray();

            for (Module m : ModuleManager.get().getModules()) {
                JsonObject mj = new JsonObject();
                mj.addProperty("name", m.getName());
                mj.addProperty("enabled", m.isEnabled());
                mj.addProperty("keyBind", m.getKeyBind());

                JsonObject settingsJson = new JsonObject();
                for (Setting<?> s : m.getSettings()) {
                    if (s instanceof BooleanSetting bs) {
                        settingsJson.addProperty(s.getName(), bs.get());
                    } else if (s instanceof NumberSetting ns) {
                        settingsJson.addProperty(s.getName(), ns.get());
                    } else if (s instanceof ModeSetting ms) {
                        settingsJson.addProperty(s.getName(), ms.get());
                    }
                }
                mj.add("settings", settingsJson);
                modulesJson.add(mj);
            }

            root.add("modules", modulesJson);

            try (Writer writer = Files.newBufferedWriter(configFile, StandardCharsets.UTF_8)) {
                GSON.toJson(root, writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void load() {
        if (!Files.exists(configFile)) return;

        try (Reader reader = Files.newBufferedReader(configFile, StandardCharsets.UTF_8)) {
            JsonObject root = GSON.fromJson(reader, JsonObject.class);
            if (root == null) return;

            JsonArray modulesJson = root.getAsJsonArray("modules");
            if (modulesJson == null) return;

            for (JsonElement el : modulesJson) {
                JsonObject mj = el.getAsJsonObject();
                String name = mj.get("name").getAsString();

                ModuleManager.get().getByName(name).ifPresent(m -> {
                    m.setEnabled(mj.get("enabled").getAsBoolean());
                    m.setKeyBind(mj.get("keyBind").getAsInt());

                    JsonObject settingsJson = mj.getAsJsonObject("settings");
                    if (settingsJson == null) return;

                    for (Setting<?> s : m.getSettings()) {
                        if (!settingsJson.has(s.getName())) continue;

                        if (s instanceof BooleanSetting bs) {
                            bs.set(settingsJson.get(s.getName()).getAsBoolean());
                        } else if (s instanceof NumberSetting ns) {
                            ns.set(settingsJson.get(s.getName()).getAsDouble());
                        } else if (s instanceof ModeSetting ms) {
                            ms.set(settingsJson.get(s.getName()).getAsString());
                        }
                    }
                });
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
