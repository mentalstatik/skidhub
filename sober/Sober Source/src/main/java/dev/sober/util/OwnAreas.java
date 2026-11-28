package dev.sober.util;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.sober.SoberClient;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.ChunkPos;

public final class OwnAreas {
   private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("soberclient-areas.json");
   private static final Gson GSON = new Gson();
   private static final Map<String, Set<Long>> AREAS = new HashMap<>();
   private static boolean loaded;

   private OwnAreas() {
   }

   public static String currentKey() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world == null) {
         return null;
      }

      String server;
      if (mc.getCurrentServerEntry() != null) {
         server = mc.getCurrentServerEntry().address.toLowerCase();
      } else if (mc.getServer() != null) {
         server = "singleplayer:" + mc.getServer().getSaveProperties().getLevelName();
      } else {
         server = "unknown";
      }

      return server + "|" + mc.world.getRegistryKey().getValue();
   }

   public static synchronized Set<Long> get(String key) {
      load();
      return AREAS.computeIfAbsent(key, k -> new HashSet<>());
   }

   public static synchronized void add(String key, ChunkPos pos) {
      if (get(key).add(pos.toLong())) {
         save();
      }
   }

   public static synchronized void clear(String key) {
      if (!get(key).isEmpty()) {
         AREAS.get(key).clear();
         save();
      }
   }

   public static synchronized void reset() {
      AREAS.clear();
      loaded = false;
   }

   public static synchronized boolean isNear(String key, ChunkPos pos, int radius) {
      for (long packed : get(key)) {
         int x = ChunkPos.getPackedX(packed);
         int z = ChunkPos.getPackedZ(packed);
         if (Math.abs(x - pos.x) <= radius && Math.abs(z - pos.z) <= radius) {
            return true;
         }
      }

      return false;
   }

   private static void load() {
      if (!loaded) {
         loaded = true;
         if (Files.exists(FILE)) {
            try {
               JsonObject root = JsonParser.parseString(Files.readString(FILE, StandardCharsets.UTF_8)).getAsJsonObject();

               for (Entry<String, JsonElement> entry : root.entrySet()) {
                  Set<Long> set = new HashSet<>();

                  for (JsonElement element : entry.getValue().getAsJsonArray()) {
                     set.add(element.getAsLong());
                  }

                  AREAS.put(entry.getKey(), set);
               }
            } catch (Exception e) {
               SoberClient.LOG.error("Could not load own areas", e);
            }
         }
      }
   }

   private static void save() {
      JsonObject root = new JsonObject();

      for (Entry<String, Set<Long>> entry : AREAS.entrySet()) {
         if (!entry.getValue().isEmpty()) {
            JsonArray array = new JsonArray();

            for (long packed : entry.getValue()) {
               array.add(packed);
            }

            root.add(entry.getKey(), array);
         }
      }

      try {
         Files.createDirectories(FILE.getParent());
         Files.writeString(FILE, GSON.toJson(root), StandardCharsets.UTF_8);
      } catch (Exception e) {
         SoberClient.LOG.error("Could not save own areas", e);
      }
   }
}
