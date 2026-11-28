package dev.sober.gui;

import dev.sober.SoberClient;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;

public final class BrandTextures {
   private static final Map<String, List<BrandTextures.Sprite>> CACHE = new HashMap<>();

   private BrandTextures() {
   }

   public static BrandTextures.Sprite get(String name) {
      List<BrandTextures.Sprite> levels = levels(name);
      return levels.isEmpty() ? null : levels.get(0);
   }

   public static BrandTextures.Sprite fit(String name, float pixels) {
      List<BrandTextures.Sprite> levels = levels(name);
      if (levels.isEmpty()) {
         return null;
      }

      BrandTextures.Sprite best = levels.get(0);

      for (BrandTextures.Sprite sprite : levels) {
         if (Math.max(sprite.width(), sprite.height()) >= pixels) {
            best = sprite;
         }
      }

      return best;
   }

   private static List<BrandTextures.Sprite> levels(String name) {
      List<BrandTextures.Sprite> cached = CACHE.get(name);
      if (cached != null) {
         return cached;
      }

      List<BrandTextures.Sprite> levels = new ArrayList<>();

      try (InputStream stream = MinecraftClient.getInstance().getResourceManager().open(Identifier.of("sober", "textures/brand/" + name + ".png"))) {
         NativeImage image = NativeImage.read(stream);
         int level = 0;

         while (true) {
            Identifier id = Identifier.of("sober", "dynamic/brand_" + name + "_" + level);
            levels.add(new BrandTextures.Sprite(id, image.getWidth(), image.getHeight()));
            NativeImage next = image.getWidth() >= 48 && image.getHeight() >= 48 && level < 4 ? half(image) : null;
            Smooth.register(id, image);
            if (next == null) {
               break;
            }

            image = next;
            level++;
         }
      } catch (Exception e) {
         SoberClient.LOG.warn("Could not load SoberClient texture {}", name, e);
      }

      CACHE.put(name, levels);
      return levels;
   }

   private static NativeImage half(NativeImage src) {
      int w = Math.max(1, src.getWidth() / 2);
      int h = Math.max(1, src.getHeight() / 2);
      NativeImage out = new NativeImage(w, h, false);

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            long a = 0L;
            long r = 0L;
            long g = 0L;
            long b = 0L;

            for (int dy = 0; dy < 2; dy++) {
               for (int dx = 0; dx < 2; dx++) {
                  int c = src.getColorArgb(Math.min(src.getWidth() - 1, x * 2 + dx), Math.min(src.getHeight() - 1, y * 2 + dy));
                  int ca = c >>> 24;
                  a += ca;
                  r += (long)(c >> 16 & 0xFF) * ca;
                  g += (long)(c >> 8 & 0xFF) * ca;
                  b += (long)(c & 0xFF) * ca;
               }
            }

            int outA = (int)(a / 4L);
            int outR = a == 0L ? 0 : (int)(r / a);
            int outG = a == 0L ? 0 : (int)(g / a);
            int outB = a == 0L ? 0 : (int)(b / a);
            out.setColorArgb(x, y, outA << 24 | outR << 16 | outG << 8 | outB);
         }
      }

      return out;
   }

   public record Sprite(Identifier id, int width, int height) {
   }
}
