package com.drdonut.modules;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class BlockListSetting extends Setting<List<BlockHighlightEntry>> {

    public static final int DEFAULT_COLOR;

    private final Set<Identifier> targetIds = new HashSet<>();

    public BlockListSetting(String name, String description) {
        super(name, description, new ArrayList<>());
    }

    public List<BlockHighlightEntry> targets() {
        return this.value;
    }

    public int size() {
        return this.value.size();
    }

    public long enabledCount() {
        return this.value.stream().filter(entry -> entry.enabled.get()).count();
    }

    public boolean contains(Identifier id) {
        return this.targetIds.contains(id);
    }

    public BlockHighlightEntry find(Block block) {
        if (block == null) {
            return null;
        }
        Identifier id = Registries.BLOCK.getId(block);
        if (id != null && this.targetIds.contains(id)) {
            for (BlockHighlightEntry entry : this.value) {
                if (entry.id().equals(id)) {
                    return entry;
                }
            }
            return null;
        } else {
            return null;
        }
    }

    public boolean isActive(Block block) {
        BlockHighlightEntry entry = this.find(block);
        return entry != null && entry.enabled.get();
    }

    public BlockHighlightEntry add(Block block, boolean enabled, int color) {
        if (block != null && block != Blocks.field_10124) {
            Identifier id = Registries.BLOCK.getId(block);
            if (id != null && !this.targetIds.contains(id)) {
                BlockHighlightEntry entry = new BlockHighlightEntry(id, block, enabled, color);
                this.value.add(entry);
                this.targetIds.add(id);
                return entry;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public void remove(BlockHighlightEntry entry) {
        if (this.value.remove(entry)) {
            this.targetIds.remove(entry.id());
        }
    }

    public void clear() {
        this.value.clear();
        this.targetIds.clear();
    }

    public List<Block> searchRegistry(String queryText, int limit) {
        String query = queryText == null ? "" : queryText.trim().toLowerCase(Locale.ROOT);
        ArrayList<Block> matches = new ArrayList<>();
        if (!query.isEmpty() && limit > 0) {
            for (Block block : Registries.BLOCK) {
                if (block != Blocks.field_10124 && block != Blocks.field_10543 && block != Blocks.field_10243) {
                    Identifier id = Registries.BLOCK.getId(block);
                    if (id != null && !this.targetIds.contains(id)) {
                        String path = id.getPath().toLowerCase(Locale.ROOT);
                        String namespace = id.getNamespace().toLowerCase(Locale.ROOT);
                        String displayName = displayName(block).toLowerCase(Locale.ROOT);
                        if (path.contains(query) || namespace.contains(query) || displayName.contains(query)) {
                            matches.add(block);
                            if (matches.size() >= limit) {
                                break;
                            }
                        }
                    }
                }
            }
            return matches;
        } else {
            return matches;
        }
    }

    public static String displayName(Block block) {
        try {
            return block.getName().getString();
        } catch (Throwable exception) {
            Identifier id = Registries.BLOCK.getId(block);
            return id != null ? id.getPath() : "block";
        }
    }

    public void seedDefaults() {
        this.clear();
        this.add(Blocks.field_10442, true, -16711736);
        this.add(Blocks.field_29029, true, -16711736);
        this.add(Blocks.field_10013, false, -16711868);
        this.add(Blocks.field_29220, false, -16711868);
        this.add(Blocks.field_22109, true, -39356);
        this.add(Blocks.field_23077, false, -10496);
        this.add(Blocks.field_10571, false, -10496);
        this.add(Blocks.field_29026, false, -10496);
        this.add(Blocks.field_10212, false, -3618616);
        this.add(Blocks.field_29027, false, -3618616);
        this.add(Blocks.field_10418, false, -12303292);
        this.add(Blocks.field_29219, false, -12303292);
        this.add(Blocks.field_27120, false, -4689101);
        this.add(Blocks.field_29221, false, -4689101);
        this.add(Blocks.field_10090, false, -12490271);
        this.add(Blocks.field_29028, false, -12490271);
        this.add(Blocks.field_10080, false, -65536);
        this.add(Blocks.field_29030, false, -65536);
        this.add(Blocks.field_10260, false, -7846657);
        this.add(Blocks.field_10398, false, -12255250);
        this.add(Blocks.field_10034, false, -22016);
    }

    @Override
    public JsonElement toJson() {
        JsonArray jsonArray = new JsonArray();
        for (BlockHighlightEntry entry : this.value) {
            JsonObject entryJson = new JsonObject();
            entryJson.addProperty("id", entry.id().toString());
            entryJson.addProperty("enabled", entry.enabled.get());
            entryJson.addProperty("color", entry.color.get());
            jsonArray.add(entryJson);
        }
        return jsonArray;
    }

    @Override
    public void fromJson(JsonElement json) {
        if (json != null && json.isJsonArray()) {
            this.clear();
            Iterator<JsonElement> iterator = json.getAsJsonArray().iterator();
            while (iterator.hasNext()) {
                JsonObject entryJson;
                Identifier id;
                JsonElement element = (JsonElement) iterator.next();
                if (element.isJsonObject()) {
                    entryJson = element.getAsJsonObject();
                    if (entryJson.has("id")) {
                        try {
                            id = Identifier.of(entryJson.get("id").getAsString());
                        } catch (Exception ignored) {
                            continue;
                        }
                        Block block = (Block) Registries.BLOCK.get(id);
                        if (block != null && block != Blocks.field_10124) {
                            boolean enabled = !entryJson.has("enabled") || entryJson.get("enabled").getAsBoolean();
                            int color = entryJson.has("color") ? entryJson.get("color").getAsInt() : -16711736;
                            this.add(block, enabled, color);
                        }
                    }
                }
            }
        }
    }

    static {
        DEFAULT_COLOR = -16711736;
    }
}
