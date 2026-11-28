package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Module;
import com.drdonut.module.ModuleManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;

public class ClientConfig {

    private static final Gson gson;

    private final Path configPath = FabricLoader.getInstance().getConfigDir().resolve("sixsevenclient.json");

    private final ModuleManager moduleManager;

    private final ThemeManager themes;

    private final Map<String, ConfigSection> sections = new LinkedHashMap<>();

    public ClientConfig(ModuleManager moduleManager, ThemeManager themeManager) {
        this.moduleManager = moduleManager;
        this.themes = themeManager;
    }

    public void addSection(String name, Supplier<JsonObject> supplier, Consumer<JsonObject> consumer) {
        this.sections.put(name, new ConfigSection(supplier, consumer));
    }

    public JsonObject captureState() {
        JsonObject root = new JsonObject();
        root.add("theme", this.themes.toJson());
        JsonObject modulesJson = new JsonObject();
        for (Module module : this.moduleManager.all()) {
            JsonObject moduleJson = new JsonObject();
            moduleJson.addProperty("enabled", module.isEnabled());
            moduleJson.add("keybind", module.getKeybind().toJson());
            JsonObject settingsJson = new JsonObject();
            for (Setting setting : module.getSettings()) {
                settingsJson.add(setting.getName(), setting.toJson());
            }
            moduleJson.add("settings", settingsJson);
            modulesJson.add(module.getName() + "@" + module.getCategory().name(), moduleJson);
        }
        root.add("modules", modulesJson);
        for (Entry sectionEntry : this.sections.entrySet()) {
            root.add((String) sectionEntry.getKey(), (JsonElement) ((ConfigSection) sectionEntry.getValue()).save().get());
        }
        return root;
    }

    public void applyState(JsonObject root) {
        if (root != null) {
            if (root.has("theme") && root.get("theme").isJsonObject()) {
                this.themes.fromJson(root.getAsJsonObject("theme"));
            }
            if (root.has("modules") && root.get("modules").isJsonObject()) {
                JsonObject modulesJson = root.getAsJsonObject("modules");
                for (Module module : this.moduleManager.all()) {
                    JsonObject moduleJson = modulesJson.getAsJsonObject(module.getName() + "@" + module.getCategory().name());
                    if (moduleJson == null && "Animations".equals(module.getName())) {
                        moduleJson = modulesJson.getAsJsonObject("SwingSpeed@CLIENT");
                    }
                    if (moduleJson != null) {
                        if (moduleJson.has("enabled") && moduleJson.get("enabled").getAsBoolean() != module.isEnabled()) {
                            module.setEnabled(moduleJson.get("enabled").getAsBoolean());
                        }
                        if (moduleJson.has("keybind")) {
                            module.getKeybind().fromJson(moduleJson.get("keybind"));
                        }
                        JsonObject settingsJson = moduleJson.getAsJsonObject("settings");
                        if (settingsJson != null) {
                            for (Setting setting : module.getSettings()) {
                                if (settingsJson.has(setting.getName())) {
                                    setting.fromJson(settingsJson.get(setting.getName()));
                                } else if ("Animations".equals(module.getName()) && "Swing Speed".equals(setting.getName()) && settingsJson.has("Speed")) {
                                    setting.fromJson(settingsJson.get("Speed"));
                                }
                            }
                        }
                    }
                }
            }
            for (Entry sectionEntry : this.sections.entrySet()) {
                if (root.has((String) sectionEntry.getKey()) && root.get((String) sectionEntry.getKey()).isJsonObject()) {
                    ((ConfigSection) sectionEntry.getValue()).load().accept(root.getAsJsonObject((String) sectionEntry.getKey()));
                }
            }
        }
    }

    public synchronized void save() {
        try {
            Files.createDirectories(this.configPath.getParent());
            Files.writeString(this.configPath, gson.toJson(this.captureState()));
        } catch (IOException exception) {
            SixSevenClient.LOGGER.error("Failed to save config", exception);
        }
    }

    public synchronized void load() {
        if (Files.exists(this.configPath)) {
            JsonObject configJson;
            try {
                configJson = JsonParser.parseString(Files.readString(this.configPath)).getAsJsonObject();
            } catch (Exception exception) {
                SixSevenClient.LOGGER.error("Failed to read config, using defaults", exception);
                return;
            }
            this.applyState(configJson);
        }
    }

    static {
        gson = new GsonBuilder().setPrettyPrinting().create();
    }
}
