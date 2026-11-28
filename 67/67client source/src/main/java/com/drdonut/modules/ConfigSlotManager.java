package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public class ConfigSlotManager {

    public static final int SLOT_COUNT;

    public static final int CONFIG_VERSION;

    public static final String FORMAT;

    private static final Gson GSON;

    public static volatile boolean applying;

    private final ClientConfig config;

    private final Path dir;

    private final ConfigSlot[] slots = new ConfigSlot[5];

    private int active = -1;

    public ConfigSlotManager(ClientConfig clientConfig) {
        this.config = clientConfig;
        this.dir = FabricLoader.getInstance().getConfigDir().resolve("sixsevenclient-configs");
        for (int index = 0; index < 5; index++) {
            this.slots[index] = new ConfigSlot(index);
        }
    }

    public static String defaultName(int slotIndex) {
        return "Config " + (slotIndex + 1);
    }

    public ConfigSlot slot(int slotIndex) {
        return this.slots[slotIndex];
    }

    public ConfigSlot[] slots() {
        return this.slots;
    }

    public int activeIndex() {
        return this.active;
    }

    public Path directory() {
        return this.dir;
    }

    public void loadAll() {
        for (int slotIndex = 0; slotIndex < 5; slotIndex++) {
            this.refreshSlot(slotIndex);
        }
        JsonObject indexJson = this.readJson(this.dir.resolve("index.json"));
        if (indexJson != null && indexJson.has("active")) {
            int activeIndex = indexJson.get("active").getAsInt();
            if (activeIndex >= 0 && activeIndex < 5 && this.slots[activeIndex].filled) {
                this.active = activeIndex;
            }
        }
    }

    private void refreshSlot(int slotIndex) {
        ConfigSlot configSlot = this.slots[slotIndex];
        JsonObject slotJson = this.readJson(this.slotPath(slotIndex));
        JsonObject state = this.extractState(slotJson);
        if (state == null) {
            configSlot.filled = false;
            configSlot.savedAtMillis = 0L;
            configSlot.name = defaultName(slotIndex);
        } else {
            configSlot.filled = true;
            configSlot.name = slotJson.has("name") && !slotJson.get("name").getAsString().isBlank() ? slotJson.get("name").getAsString() : defaultName(slotIndex);
            configSlot.savedAtMillis = slotJson.has("savedAt") ? slotJson.get("savedAt").getAsLong() : 0L;
        }
    }

    public boolean save(int slotIndex) {
        ConfigSlot configSlot2 = this.slots[slotIndex];
        JsonObject slotJson = new JsonObject();
        slotJson.addProperty("format", "67client-config");
        slotJson.addProperty("version", 1);
        slotJson.addProperty("name", configSlot2.name);
        slotJson.addProperty("savedAt", System.currentTimeMillis());
        slotJson.addProperty("client", "1.6.2");
        slotJson.add("state", this.config.captureState());
        if (!this.write(this.slotPath(slotIndex), slotJson)) {
            return false;
        }
        this.refreshSlot(slotIndex);
        return true;
    }

    public boolean activate(int slotIndex) {
        JsonObject state = this.extractState(this.readJson(this.slotPath(slotIndex)));
        if (state == null) {
            return false;
        }
        applying = true;
        try {
            this.config.applyState(state);
        } finally {
            applying = false;
        }
        this.active = slotIndex;
        this.writeIndex();
        return true;
    }

    public boolean delete(int slotIndex) {
        try {
            Files.deleteIfExists(this.slotPath(slotIndex));
        } catch (IOException exception) {
            SixSevenClient.LOGGER.error("Failed to delete config file {}", this.slotPath(slotIndex).getFileName(), exception);
            return false;
        }
        if (this.active == slotIndex) {
            this.active = -1;
            this.writeIndex();
        }
        this.refreshSlot(slotIndex);
        return true;
    }

    public boolean rename(int slotIndex, String name) {
        ConfigSlot configSlot3 = this.slots[slotIndex];
        String sanitizedName = this.sanitizeName(name);
        if (sanitizedName.isEmpty()) {
            sanitizedName = defaultName(slotIndex);
        }
        configSlot3.name = sanitizedName;
        if (!configSlot3.filled) {
            return true;
        }
        JsonObject slotJson = this.readJson(this.slotPath(slotIndex));
        if (slotJson == null) {
            return false;
        }
        slotJson.addProperty("name", sanitizedName);
        return this.write(this.slotPath(slotIndex), slotJson);
    }

    public String export(int slotIndex) {
        JsonObject slotJson = this.readJson(this.slotPath(slotIndex));
        if (this.extractState(slotJson) == null) {
            return null;
        }
        String json = GSON.toJson(slotJson);
        String filename = this.sanitizeFileName(this.slots[slotIndex].name);
        this.write(this.dir.resolve(filename + ".indexJson"), slotJson);
        return json;
    }

    public ConfigImportResult importInto(int slotIndex, String jsonText) {
        if (jsonText != null && !jsonText.isBlank()) {
            JsonObject imported;
            try {
                imported = JsonParser.parseString(jsonText).getAsJsonObject();
            } catch (Exception exception2) {
                return new ConfigImportResult(false, "Not valid config JSON");
            }
            if (imported.has("version") && imported.get("version").isJsonPrimitive() && imported.get("version").getAsInt() > 1) {
                return new ConfigImportResult(false, "Config is from a newer client");
            }
            JsonObject state = this.extractState(imported);
            if (state == null) {
                return new ConfigImportResult(false, "No config data found");
            }
            ConfigSlot configSlot4 = this.slots[slotIndex];
            String name = imported.has("name") && !imported.get("name").getAsString().isBlank() ? this.sanitizeName(imported.get("name").getAsString()) : configSlot4.name;
            JsonObject slotJson = new JsonObject();
            slotJson.addProperty("format", "67client-config");
            slotJson.addProperty("version", 1);
            slotJson.addProperty("name", name);
            slotJson.addProperty("savedAt", imported.has("savedAt") ? imported.get("savedAt").getAsLong() : System.currentTimeMillis());
            if (imported.has("client")) {
                slotJson.addProperty("client", imported.get("client").getAsString());
            }
            slotJson.add("state", state);
            if (!this.write(this.slotPath(slotIndex), slotJson)) {
                return new ConfigImportResult(false, "Couldn't write the slot file");
            }
            this.refreshSlot(slotIndex);
            return new ConfigImportResult(true, "Imported \"" + configSlot4.name + "\"");
        } else {
            return new ConfigImportResult(false, "Clipboard is empty");
        }
    }

    private JsonObject extractState(JsonObject json) {
        if (json == null) {
            return null;
        } else if (json.has("state") && json.get("state").isJsonObject()) {
            return json.getAsJsonObject("state");
        } else {
            return json.has("modules") && json.get("modules").isJsonObject() ? json : null;
        }
    }

    private Path slotPath(int slotIndex) {
        return this.dir.resolve("slot" + (slotIndex + 1) + ".indexJson");
    }

    private void writeIndex() {
        JsonObject indexJson = new JsonObject();
        indexJson.addProperty("active", this.active);
        this.write(this.dir.resolve("index.json"), indexJson);
    }

    private JsonObject readJson(Path path) {
        if (!Files.exists(path)) {
            return null;
        }
        try {
            return JsonParser.parseString(Files.readString(path)).getAsJsonObject();
        } catch (Exception exception3) {
            SixSevenClient.LOGGER.warn("Ignoring unreadable config file {}", path.getFileName(), exception3);
            return null;
        }
    }

    private boolean write(Path path2, JsonObject json) {
        try {
            Files.createDirectories(this.dir);
            Files.writeString(path2, GSON.toJson(json));
            return true;
        } catch (IOException exception4) {
            SixSevenClient.LOGGER.error("Failed to write config file {}", path2.getFileName(), exception4);
            return false;
        }
    }

    private String sanitizeName(String name2) {
        if (name2 == null) {
            return "";
        }
        String sanitized = name2.replaceAll("[\\r\\n\\t]", " ").trim();
        return sanitized.length() > 24 ? sanitized.substring(0, 24) : sanitized;
    }

    private String sanitizeFileName(String name3) {
        String filename = name3.replaceAll("[^a-zA-Z0-9-_ ]", "").trim().replace((char) 32, (char) 95);
        return filename.isEmpty() ? "config" : filename;
    }

    static {
        FORMAT = "67client-config";
        CONFIG_VERSION = 1;
        SLOT_COUNT = 5;
        GSON = new GsonBuilder().setPrettyPrinting().create();
    }
}
