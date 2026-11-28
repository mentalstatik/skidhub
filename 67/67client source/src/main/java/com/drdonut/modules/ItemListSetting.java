package com.drdonut.modules;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.item.Item;

public class ItemListSetting extends Setting<List<ItemListEntry>> {

    private final Map<String, ItemListEntry> entriesByKey = new LinkedHashMap<>();

    public ItemListSetting(String name, String description) {
        super(name, description, new ArrayList<>());
    }

    public ItemListEntry add(String key, String label, Item item, boolean enabled, int color) {
        ItemListEntry entry = new ItemListEntry(key, label, item, enabled, color);
        this.value.add(entry);
        this.entriesByKey.put(key, entry);
        return entry;
    }

    public List<ItemListEntry> entries() {
        return this.value;
    }

    public ItemListEntry get(String key) {
        return this.entriesByKey.get(key);
    }

    public boolean isEnabled(String key) {
        ItemListEntry entry = this.entriesByKey.get(key);
        return entry != null && entry.enabledSetting.get();
    }

    public int color(String key) {
        ItemListEntry entry = this.entriesByKey.get(key);
        return entry != null ? entry.colorSetting.get() : -1;
    }

    public int size() {
        return this.value.size();
    }

    public long enabledCount() {
        return this.value.stream().filter(entry -> entry.enabledSetting.get()).count();
    }

    @Override
    public JsonElement toJson() {
        JsonArray jsonArray = new JsonArray();
        for (ItemListEntry entry : this.value) {
            JsonObject json = new JsonObject();
            json.addProperty("key", entry.key());
            json.addProperty("enabled", entry.enabledSetting.get());
            json.addProperty("color", entry.colorSetting.get());
            jsonArray.add(json);
        }
        return jsonArray;
    }

    @Override
    public void fromJson(JsonElement element) {
        if (element != null && element.isJsonArray()) {
            for (JsonElement entryElement : element.getAsJsonArray()) {
                if (entryElement.isJsonObject()) {
                    JsonObject entryObject = entryElement.getAsJsonObject();
                    if (entryObject.has("key")) {
                        ItemListEntry existing = this.entriesByKey.get(entryObject.get("key").getAsString());
                        if (existing != null) {
                            if (entryObject.has("enabled")) {
                                existing.enabledSetting.set(entryObject.get("enabled").getAsBoolean());
                            }
                            if (entryObject.has("color")) {
                                existing.colorSetting.set(entryObject.get("color").getAsInt());
                            }
                        }
                    }
                }
            }
        }
    }
}
