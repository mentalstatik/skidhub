package dev.larp.addon.noise;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.math.BlockPos;

public final class NoiseRegistry {
   private final RandomSplitter dv;
   private final Map<String, NoiseBlend> cache;

   public NoiseRegistry(long var1) {
      HashMap var4 = new HashMap();
      this.cache = var4;
      RandomSplitter var9 = RandomSplitter.forSeed(var1);
      this.dv = var9;
   }

   public NoiseBlend get(String var1) {
      return this.cache.computeIfAbsent(var1, this::cr);
   }

   private NoiseBlend cr(String var1) {
      String var15;
      if (var1.startsWith("minecraft:")) {
         var15 = var1.substring(10);
      } else {
         var15 = var1;
      }

      JsonObject var18 = loadJson("worldgen/noise/" + var15 + ".json");
      if (var18 == null) {
         String var51 = "no noise params for " + var1;
         throw new RuntimeException(var51);
      } else {
         int var23 = var18.get("firstOctave").getAsInt();
         JsonArray var25 = var18.getAsJsonArray("amplitudes");
         double[] var28 = new double[var25.size()];

         for (int var11 = 0; var11 < var25.size(); var11++) {
            var28[var11] = var25.get(var11).getAsDouble();
         }

         Xoroshiro var60 = this.dv.fromHashOf(var1);
         return new NoiseBlend(var60, var23, var28);
      }
   }

   static JsonObject loadJson(String resource) {
      String path = "data/minecraft/" + resource;
      ClassLoader[] loaders = new ClassLoader[]{
         BlockPos.class.getClassLoader(), NoiseRegistry.class.getClassLoader(), Thread.currentThread().getContextClassLoader()
      };

      for (ClassLoader loader : loaders) {
         if (loader != null) {
            try (InputStream in = loader.getResourceAsStream(path)) {
               if (in != null) {
                  return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
               }
            } catch (Exception var12) {
               throw new RuntimeException(var12);
            }
         }
      }

      throw new RuntimeException("not found: " + path);
   }

   public Xoroshiro sourceFor(String var1) {
      return this.dv.fromHashOf(var1);
   }
}
