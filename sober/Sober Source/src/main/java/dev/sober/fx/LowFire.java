package dev.sober.fx;

import dev.sober.gui.Smooth;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;

public final class LowFire {
   private static final Identifier FIRE_0 = Identifier.ofVanilla("block/fire_0");
   private static final Identifier FIRE_1 = Identifier.ofVanilla("block/fire_1");
   private static final int[][] RAMP = new int[][]{{0, 36, 18, 110}, {90, 70, 48, 220}, {155, 120, 84, 255}, {205, 178, 146, 255}, {255, 246, 240, 255}};
   private static final int[] TONGUES = new int[]{11758591, 15312639, 13602047, 16038143};
   private static float shown;
   private static long last;

   private LowFire() {
   }

   public static void recolor(Identifier id, NativeImage image) {
      if (image != null && (FIRE_0.equals(id) || FIRE_1.equals(id))) {
         for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
               int c = image.getColorArgb(x, y);
               int a = c >>> 24;
               if (a != 0) {
                  int light = Math.round((c >> 16 & 0xFF) * 0.299F + (c >> 8 & 0xFF) * 0.587F + (c & 0xFF) * 0.114F);
                  light = Math.min(255, Math.round(light * 1.08F));
                  int k = 0;

                  while (k < RAMP.length - 2 && light > RAMP[k + 1][0]) {
                     k++;
                  }

                  int[] from = RAMP[k];
                  int[] to = RAMP[k + 1];
                  float t = Math.max(0.0F, Math.min(1.0F, (float)(light - from[0]) / Math.max(1, to[0] - from[0])));
                  int r = Math.round(from[1] + (to[1] - from[1]) * t);
                  int g = Math.round(from[2] + (to[2] - from[2]) * t);
                  int b = Math.round(from[3] + (to[3] - from[3]) * t);
                  image.setColorArgb(x, y, a << 24 | r << 16 | g << 8 | b);
               }
            }
         }
      }
   }

   private static float hash(int i) {
      int h = i * 374761393 + 668265263;
      h = (h ^ h >>> 13) * 1274126177;
      return ((h ^ h >>> 16) & 65535) / 65535.0F;
   }

   private static int alpha(int rgb, float a) {
      return Math.round(Math.max(0.0F, Math.min(1.0F, a)) * 255.0F) << 24 | rgb & 16777215;
   }

   public static void render(DrawContext context) {
      MinecraftClient mc = MinecraftClient.getInstance();
      long now = System.nanoTime();
      float delta = last == 0L ? 0.0F : Math.min(0.1F, (float)(now - last) / 1.0E9F);
      last = now;
      boolean burning = mc.player != null && mc.getCameraEntity() == mc.player && mc.options.getPerspective().isFirstPerson() && mc.player.doesRenderOnFire();
      float target = burning ? 1.0F : 0.0F;
      shown = shown + (target - shown) * (1.0F - (float)Math.exp(-(burning ? 9.0F : 4.5F) * delta));
      if (shown < 0.005F) {
         shown = burning ? shown : 0.0F;
      } else {
         int w = context.getScaledWindowWidth();
         int h = context.getScaledWindowHeight();
         float t = (float)(now % 3600000000000L) / 1.0E9F;
         float band = h * 0.15F;
         context.fillGradient(0, Math.round(h - band * 1.5F), w, h, alpha(13208575, 0.0F), alpha(14854399, 0.5F * shown));
         int count = Math.max(10, w / 24);

         for (int i = 0; i < count; i++) {
            float x = (i + 0.5F) / count * w + (float)Math.sin(t * 0.8F + i * 1.7F) * 7.0F;
            float flicker = 0.62F + 0.38F * (float)Math.sin(t * (2.4F + i % 5 * 0.41F) + i * 2.3F);
            float tall = band * (0.75F + 0.55F * hash(i)) * flicker;
            int color = TONGUES[i % TONGUES.length];

            for (int k = 0; k < 3; k++) {
               float y = h - tall * (0.12F + 0.34F * k);
               float radius = tall * (0.58F - 0.14F * k);
               float sway = (float)Math.sin(t * 3.1F + i * 1.3F + k) * (1.5F + k);
               Smooth.softDot(context, x + sway, y, radius, alpha(color, (0.42F - 0.1F * k) * shown));
            }
         }

         for (int i = 0; i < 28; i++) {
            float speed = 0.1F + 0.09F * hash(i * 13 + 1);
            float p = (t * speed + hash(i * 7 + 3)) % 1.0F;
            float x = hash(i * 31 + 5) * w + (float)Math.sin(t * 1.3F + i) * 14.0F;
            float y = h - p * h * 0.58F;
            float fade = (1.0F - p) * Math.min(1.0F, p / 0.08F) * shown;
            float twinkle = 0.6F + 0.4F * (float)Math.sin(t * 9.0F + i * 3.1F);
            Smooth.softDot(context, x, y, 1.5F + 1.3F * hash(i * 17), alpha(i % 2 == 0 ? 16769279 : 15772668, 0.95F * fade * twinkle));
         }
      }
   }
}
