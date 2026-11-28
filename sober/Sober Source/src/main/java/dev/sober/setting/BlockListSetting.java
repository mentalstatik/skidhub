package dev.sober.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class BlockListSetting extends Setting<Set<Block>> {
   private final Map<Block, Integer> colors = new ConcurrentHashMap<>();

   public BlockListSetting(String name, String description, Block... defaults) {
      super(name, description, Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(defaults))));
   }

   public boolean contains(Block block) {
      return this.value.contains(block);
   }

   public void toggle(Block block) {
      Set<Block> next = new LinkedHashSet<>(this.value);
      if (!next.remove(block)) {
         next.add(block);
      }

      this.set(Collections.unmodifiableSet(next));
   }

   public void clear() {
      this.set(Collections.unmodifiableSet(new LinkedHashSet<>()));
   }

   public Integer color(Block block) {
      return this.colors.get(block);
   }

   public void setColor(Block block, Integer rgb) {
      if (rgb == null) {
         this.colors.remove(block);
      } else {
         this.colors.put(block, rgb & 16777215);
      }
   }

   @Override
   public String display() {
      return this.value.size() == 1 ? "1 block" : this.value.size() + " blocks";
   }

   @Override
   public JsonElement save() {
      JsonObject object = new JsonObject();
      JsonArray array = new JsonArray();

      for (Block block : this.value) {
         array.add(Registries.BLOCK.getId(block).toString());
      }

      object.add("blocks", array);
      JsonObject colorObject = new JsonObject();

      for (Entry<Block, Integer> entry : this.colors.entrySet()) {
         colorObject.addProperty(Registries.BLOCK.getId(entry.getKey()).toString(), String.format("%06X", entry.getValue()));
      }

      object.add("colors", colorObject);
      return object;
   }

   @Override
   public void load(JsonElement element) {
      JsonArray array = null;
      this.colors.clear();
      if (element.isJsonArray()) {
         array = element.getAsJsonArray();
      } else if (element.isJsonObject()) {
         JsonObject object = element.getAsJsonObject();
         if (object.has("blocks") && object.get("blocks").isJsonArray()) {
            array = object.getAsJsonArray("blocks");
         }

         if (object.has("colors") && object.get("colors").isJsonObject()) {
            for (Entry<String, JsonElement> entry : object.getAsJsonObject("colors").entrySet()) {
               Identifier id = Identifier.tryParse(entry.getKey());
               if (id != null && Registries.BLOCK.containsId(id)) {
                  try {
                     this.colors.put((Block)Registries.BLOCK.get(id), Integer.parseInt(entry.getValue().getAsString(), 16) & 16777215);
                  } catch (NumberFormatException var8) {
                  }
               }
            }
         }
      }

      if (array != null) {
         Set<Block> loaded = new LinkedHashSet<>();

         for (JsonElement entry : array) {
            Identifier id = Identifier.tryParse(entry.getAsString());
            if (id != null && Registries.BLOCK.containsId(id)) {
               loaded.add((Block)Registries.BLOCK.get(id));
            }
         }

         this.value = Collections.unmodifiableSet(loaded);
      }
   }
}
