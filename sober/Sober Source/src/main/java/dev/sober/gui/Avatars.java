package dev.sober.gui;

import dev.sober.SoberClient;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;

public final class Avatars {
   private static final int SIZE = 64;
   private static final Map<Identifier, Identifier> CACHE = new HashMap<>();

   private Avatars() {
   }

   public static void draw(DrawContext context, SkinTextures skin, int x, int y, int size) {
      Identifier face = face(skin.body().texturePath());
      if (face == null) {
         PlayerSkinDrawer.draw(context, skin, x, y, size);
      } else {
         context.drawTexture(RenderPipelines.GUI_TEXTURED, face, x, y, 0.0F, 0.0F, size, size, 64, 64, 64, 64, -1);
      }
   }

   private static Identifier face(Identifier skin) {
      if (CACHE.containsKey(skin)) {
         return CACHE.get(skin);
      }

      Identifier result = null;
      NativeImage image = null;
      boolean owned = false;

      try {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.getTextureManager().getTexture(skin) instanceof NativeImageBackedTexture backed) {
            image = backed.getImage();
         }

         if (image == null) {
            try (InputStream stream = mc.getResourceManager().open(skin)) {
               image = NativeImage.read(stream);
               owned = true;
            }
         }

         if (image != null && image.getWidth() >= 64) {
            int scale = image.getWidth() / 64;
            int[] pixels = new int[64];

            for (int py = 0; py < 8; py++) {
               for (int px = 0; px < 8; px++) {
                  int base = image.getColorArgb((8 + px) * scale, (8 + py) * scale) | 0xFF000000;
                  int hat = image.getColorArgb((40 + px) * scale, (8 + py) * scale);
                  pixels[py * 8 + px] = blend(base, hat);
               }
            }

            int[] up = pixels;

            for (int side = 8; side < 64; side *= 2) {
               up = scale2x(up, side);
            }

            NativeImage out = new NativeImage(64, 64, false);

            for (int py = 0; py < 64; py++) {
               for (int px = 0; px < 64; px++) {
                  out.setColorArgb(px, py, up[py * 64 + px]);
               }
            }

            result = Identifier.of("sober", "dynamic/avatar_" + Integer.toHexString(skin.hashCode()));
            Smooth.register(result, out);
         }
      } catch (Exception e) {
         SoberClient.LOG.debug("Could not build avatar for {}", skin, e);
      } finally {
         if (owned && image != null) {
            image.close();
         }
      }

      CACHE.put(skin, result);
      return result;
   }

   private static int blend(int base, int top) {
      int a = top >>> 24;
      if (a == 0) {
         return base;
      }

      if (a == 255) {
         return top;
      }

      int r = ((top >> 16 & 0xFF) * a + (base >> 16 & 0xFF) * (255 - a)) / 255;
      int g = ((top >> 8 & 0xFF) * a + (base >> 8 & 0xFF) * (255 - a)) / 255;
      int b = ((top & 0xFF) * a + (base & 0xFF) * (255 - a)) / 255;
      return 0xFF000000 | r << 16 | g << 8 | b;
   }

   private static int[] scale2x(int[] source, int side) {
      int out = side * 2;
      int[] result = new int[out * out];

      for (int y = 0; y < side; y++) {
         for (int x = 0; x < side; x++) {
            int p = source[y * side + x];
            int a = source[Math.max(0, y - 1) * side + x];
            int b = source[y * side + Math.min(side - 1, x + 1)];
            int c = source[y * side + Math.max(0, x - 1)];
            int d = source[Math.min(side - 1, y + 1) * side + x];
            result[y * 2 * out + x * 2] = c == a && c != d && a != b ? a : p;
            result[y * 2 * out + x * 2 + 1] = a == b && a != c && b != d ? b : p;
            result[(y * 2 + 1) * out + x * 2] = d == c && d != b && c != a ? c : p;
            result[(y * 2 + 1) * out + x * 2 + 1] = b == d && b != a && d != c ? d : p;
         }
      }

      return result;
   }
}
