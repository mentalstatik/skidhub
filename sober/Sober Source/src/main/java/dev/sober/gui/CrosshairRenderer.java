package dev.sober.gui;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public final class CrosshairRenderer {
   private static final float[][] BOTTLE_LINES = new float[][]{
      {-0.18F, -1.16F, 0.18F, -1.16F},
      {0.18F, -1.16F, 0.18F, -1.0F},
      {0.18F, -1.0F, -0.18F, -1.0F},
      {-0.18F, -1.0F, -0.18F, -1.16F},
      {-0.14F, -1.0F, -0.14F, -0.72F},
      {0.14F, -1.0F, 0.14F, -0.72F},
      {-0.14F, -0.72F, -0.3F, -0.62F},
      {-0.3F, -0.62F, -0.42F, -0.45F},
      {0.14F, -0.72F, 0.3F, -0.62F},
      {0.3F, -0.62F, 0.42F, -0.45F},
      {-0.42F, -0.45F, -0.42F, 0.75F},
      {0.42F, -0.45F, 0.42F, 0.75F},
      {-0.42F, 0.75F, -0.3F, 0.88F},
      {-0.3F, 0.88F, 0.3F, 0.88F},
      {0.3F, 0.88F, 0.42F, 0.75F},
      {0.0F, 0.88F, 0.0F, 0.98F}
   };
   private static final float[][] BOTTLE_LABEL = new float[][]{
      {-0.27F, -0.28F, 0.27F, -0.28F}, {0.27F, -0.28F, 0.27F, 0.28F}, {0.27F, 0.28F, -0.27F, 0.28F}, {-0.27F, 0.28F, -0.27F, -0.28F}
   };
   private static final Map<String, CrosshairRenderer.Mask> CACHE = new LinkedHashMap<>();
   private static final int SUPER = 4;
   private static int counter;

   private CrosshairRenderer() {
   }

   public static void draw(
      DrawContext context, CrosshairRenderer.Shape shape, int size, int thickness, int gap, boolean outline, boolean glow, int color, float opacity
   ) {
      MinecraftClient mc = MinecraftClient.getInstance();
      int pixelsWide = mc.getWindow().getFramebufferWidth();
      int pixelsHigh = mc.getWindow().getFramebufferHeight();
      float scaleX = (float)pixelsWide / Math.max(1, context.getScaledWindowWidth());
      float scaleY = (float)pixelsHigh / Math.max(1, context.getScaledWindowHeight());
      String key = shape + "|" + size + "|" + thickness + "|" + gap;
      CrosshairRenderer.Mask mask = CACHE.get(key);
      if (mask == null) {
         mask = create(shape, size, thickness, gap);
         if (mask == null) {
            return;
         }

         CACHE.put(key, mask);
         if (CACHE.size() > 64) {
            Iterator<Entry<String, CrosshairRenderer.Mask>> oldest = CACHE.entrySet().iterator();
            CrosshairRenderer.Mask old = oldest.next().getValue();
            oldest.remove();
            mc.getTextureManager().destroyTexture(old.fill());
            mc.getTextureManager().destroyTexture(old.outline());
            mc.getTextureManager().destroyTexture(old.glow());
         }
      }

      int n = mask.size();
      int x = pixelsWide / 2 - n / 2;
      int y = pixelsHigh / 2 - n / 2;
      Matrix3x2fStack matrices = context.getMatrices();
      matrices.pushMatrix();
      matrices.identity();
      matrices.scale(1.0F / scaleX, 1.0F / scaleY);
      int alpha = Math.round(Math.max(0.0F, Math.min(1.0F, opacity)) * 255.0F);
      int tinted = Math.round((color >>> 24) / 255.0F * alpha) << 24 | color & 16777215;
      if (glow) {
         context.drawTexture(RenderPipelines.GUI_TEXTURED, mask.glow(), x, y, 0.0F, 0.0F, n, n, n, n, n, n, Math.round(alpha * 0.55F) << 24 | color & 16777215);
      }

      if (outline) {
         context.drawTexture(RenderPipelines.GUI_TEXTURED, mask.outline(), x, y, 0.0F, 0.0F, n, n, n, n, n, n, Math.round(alpha * 0.8F) << 24);
      }

      context.drawTexture(RenderPipelines.GUI_TEXTURED, mask.fill(), x, y, 0.0F, 0.0F, n, n, n, n, n, n, tinted);
      matrices.popMatrix();
   }

   public static void bar(DrawContext context, int offset, int width, int height, float progress, int color, boolean outline, float opacity, float halo) {
      MinecraftClient mc = MinecraftClient.getInstance();
      int pixelsWide = mc.getWindow().getFramebufferWidth();
      int pixelsHigh = mc.getWindow().getFramebufferHeight();
      float scaleX = (float)pixelsWide / Math.max(1, context.getScaledWindowWidth());
      float scaleY = (float)pixelsHigh / Math.max(1, context.getScaledWindowHeight());
      float alpha = Math.max(0.0F, Math.min(1.0F, opacity));
      if (!(alpha <= 0.003F)) {
         int x = pixelsWide / 2 - width / 2;
         int y = pixelsHigh / 2 + offset;
         int radius = Math.max(1, height / 2 + height % 2);
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.identity();
         matrices.scale(1.0F / scaleX, 1.0F / scaleY);
         if (halo > 0.01F) {
            Smooth.rect(context, x - 2, y - 2, width + 4, height + 4, radius + 2, tint(color, 0.22F * halo * alpha));
         }

         if (outline) {
            Smooth.rect(context, x - 1, y - 1, width + 2, height + 2, radius + 1, tint(-16777216, 0.5F * alpha));
         }

         Smooth.rect(context, x, y, width, height, radius, tint(-16777216, 0.42F * alpha));
         float filled = Math.max(0.0F, Math.min(1.0F, progress)) * width;
         int full = (int)filled;
         if (full >= radius * 2) {
            Smooth.rect(context, x, y, full, height, radius, tint(color, alpha));
         } else if (filled > 0.05F) {
            Smooth.rect(context, x, y, radius * 2, height, radius, tint(color, alpha * filled / (radius * 2.0F)));
         }

         matrices.popMatrix();
      }
   }

   private static int tint(int color, float alpha) {
      int a = Math.round(Math.max(0.0F, Math.min(1.0F, (color >>> 24) / 255.0F * alpha)) * 255.0F);
      return a << 24 | color & 16777215;
   }

   private static CrosshairRenderer.Mask create(CrosshairRenderer.Shape shape, int size, int thickness, int gap) {
      float extent = switch (shape) {
         case BOTTLE -> size * 1.6F * 1.16F + thickness + 3.0F;
         case DOT -> 0.6F + size * 0.22F + thickness * 0.5F;
         case CROSS, Y -> gap + size + thickness;
         case RING, WAVE -> size * 0.8F + gap * 0.5F + size * 0.12F + thickness;
         case SUN -> thickness * 1.2F + 1.5F + gap + size * 0.6F + thickness;
         case BRACKETS -> gap + size * 0.7F + thickness;
         case HIT -> size * 0.95F + thickness;
         case ARC -> size + thickness;
      };
      int pad = 7;
      int n = 2 * ((int)Math.ceil(extent) + pad) + 1;
      float[] fill = new float[n * n];
      float center = n / 2.0F;

      for (int py = 0; py < n; py++) {
         for (int px = 0; px < n; px++) {
            int inside = 0;

            for (int sy = 0; sy < 4; sy++) {
               for (int sx = 0; sx < 4; sx++) {
                  float x = px + (sx + 0.5F) / 4.0F - center;
                  float y = py + (sy + 0.5F) / 4.0F - center;
                  if (distance(shape, x, y, size, thickness, gap) <= 0.0F) {
                     inside++;
                  }
               }
            }

            fill[py * n + px] = inside / 16.0F;
         }
      }

      float[] outline = dilate(fill, n, 1.25F);
      float[] glow = blur(fill, n, 3);
      int id = counter++;
      return new CrosshairRenderer.Mask(
         register("crosshair_fill_" + id, fill, n, 1.0F),
         register("crosshair_outline_" + id, outline, n, 1.0F),
         register("crosshair_glow_" + id, glow, n, 1.8F),
         n
      );
   }

   private static Identifier register(String name, float[] coverage, int n, float boost) {
      NativeImage image = new NativeImage(n, n, false);

      for (int i = 0; i < n * n; i++) {
         int a = Math.round(Math.max(0.0F, Math.min(1.0F, coverage[i] * boost)) * 255.0F);
         image.setColorArgb(i % n, i / n, a << 24 | 16777215);
      }

      Identifier id = Identifier.of("sober", "dynamic/" + name);
      Smooth.register(id, image);
      return id;
   }

   private static float capsule(float x, float y, float ax, float ay, float bx, float by, float radius) {
      float dx = bx - ax;
      float dy = by - ay;
      float t = Math.max(0.0F, Math.min(1.0F, ((x - ax) * dx + (y - ay) * dy) / Math.max(1.0E-6F, dx * dx + dy * dy)));
      float qx = ax + dx * t - x;
      float qy = ay + dy * t - y;
      return (float)Math.sqrt(qx * qx + qy * qy) - radius;
   }

   private static float ray(float x, float y, double angle, float from, float to, float radius) {
      float c = (float)Math.cos(angle);
      float s = (float)Math.sin(angle);
      return capsule(x, y, c * from, s * from, c * to, s * to, radius);
   }

   private static float distance(CrosshairRenderer.Shape shape, float x, float y, int size, int thickness, int gap) {
      float r = (float)Math.sqrt(x * x + y * y);
      float half = thickness / 2.0F;
      float dot = Math.max(0.9F, thickness * 0.75F);
      switch (shape) {
         case BOTTLE: {
            float s = size * 1.6F;
            float d = r - dot * 0.85F;

            for (float[] line : BOTTLE_LINES) {
               d = Math.min(d, capsule(x, y, line[0] * s, line[1] * s, line[2] * s, line[3] * s, half));
            }

            for (float[] line : BOTTLE_LABEL) {
               d = Math.min(d, capsule(x, y, line[0] * s, line[1] * s, line[2] * s, line[3] * s, half * 0.8F));
            }

            float dropY = 1.04F * s;
            float dropR = Math.max(half * 1.4F, 0.07F * s);
            return Math.min(d, (float)Math.sqrt(x * x + (y - dropY) * (y - dropY)) - dropR);
         }
         case DOT:
            return r - (0.6F + size * 0.22F + thickness * 0.5F);
         case CROSS: {
            float d = Float.MAX_VALUE;

            for (int i = 0; i < 4; i++) {
               d = Math.min(d, ray(x, y, i * Math.PI / 2.0, gap + half, gap + size, half));
            }

            return d;
         }
         case RING: {
            float radius = size * 0.8F + gap * 0.5F;
            return Math.min(Math.abs(r - radius) - half, r - dot);
         }
         case SUN: {
            float core = thickness * 1.2F + 1.0F;
            float d = r - core;
            float start = core + 1.5F + gap;
            float end = start + size * 0.6F;

            for (int i = 0; i < 8; i++) {
               d = Math.min(d, ray(x, y, i * Math.PI / 4.0 - (Math.PI / 2), start, end, half * 0.9F));
            }

            return d;
         }
         case WAVE: {
            float radius = size * 0.8F + gap * 0.5F;
            double theta = Math.atan2(y, x);
            float wave = radius + Math.max(0.8F, size * 0.12F) * (float)Math.sin(theta * 8.0);
            return Math.min(Math.abs(r - wave) - half, r - dot);
         }
         case Y: {
            float d = r - dot;
            double[] angles = new double[]{Math.PI / 2, Math.toRadians(210.0), Math.toRadians(330.0)};

            for (double a : angles) {
               d = Math.min(d, ray(x, y, a, gap + half + 1.0F, gap + size, half));
            }

            return d;
         }
         case BRACKETS: {
            float corner = gap + size * 0.7F;
            float arm = Math.max(2.0F, size * 0.45F);
            float d = r - dot;

            for (int sx = -1; sx <= 1; sx += 2) {
               for (int sy = -1; sy <= 1; sy += 2) {
                  float cx = sx * corner;
                  float cy = sy * corner;
                  d = Math.min(d, capsule(x, y, cx, cy, cx - sx * arm, cy, half));
                  d = Math.min(d, capsule(x, y, cx, cy, cx, cy - sy * arm, half));
               }
            }

            return d;
         }
         case HIT: {
            float d = Float.MAX_VALUE;

            for (int i = 0; i < 4; i++) {
               d = Math.min(d, ray(x, y, (Math.PI / 4) + i * Math.PI / 2.0, size * 0.35F, size * 0.95F, half));
            }

            return d;
         }
         case ARC: {
            double theta = Math.atan2(x, -y);
            if (theta < 0.0) {
               theta += Math.PI * 2;
            }

            if (theta > gap / 24.0 * Math.PI * 2.0) {
               return Float.MAX_VALUE;
            }

            return Math.abs(r - size) - half;
         }
         default:
            return r - dot;
      }
   }

   private static float[] dilate(float[] source, int n, float radius) {
      float[] out = new float[n * n];
      int r = (int)Math.ceil(radius);

      for (int y = 0; y < n; y++) {
         for (int x = 0; x < n; x++) {
            float best = 0.0F;

            for (int dy = -r; dy <= r; dy++) {
               for (int dx = -r; dx <= r; dx++) {
                  int nx = x + dx;
                  int ny = y + dy;
                  if (nx >= 0 && ny >= 0 && nx < n && ny < n) {
                     float distance = (float)Math.sqrt(dx * dx + dy * dy);
                     float weight = Math.max(0.0F, Math.min(1.0F, radius + 0.5F - distance));
                     best = Math.max(best, source[ny * n + nx] * weight);
                  }
               }
            }

            out[y * n + x] = best;
         }
      }

      return out;
   }

   private static float[] blur(float[] source, int n, int radius) {
      float[] a = (float[])source.clone();

      for (int pass = 0; pass < 2; pass++) {
         float[] h = new float[n * n];

         for (int y = 0; y < n; y++) {
            for (int x = 0; x < n; x++) {
               float sum = 0.0F;

               for (int k = -radius; k <= radius; k++) {
                  int xx = Math.max(0, Math.min(n - 1, x + k));
                  sum += a[y * n + xx];
               }

               h[y * n + x] = sum / (2 * radius + 1);
            }
         }

         float[] v = new float[n * n];

         for (int y = 0; y < n; y++) {
            for (int x = 0; x < n; x++) {
               float sum = 0.0F;

               for (int k = -radius; k <= radius; k++) {
                  int yy = Math.max(0, Math.min(n - 1, y + k));
                  sum += h[yy * n + x];
               }

               v[y * n + x] = sum / (2 * radius + 1);
            }
         }

         a = v;
      }

      return a;
   }

   private record Mask(Identifier fill, Identifier outline, Identifier glow, int size) {
   }

   public enum Shape {
      BOTTLE,
      DOT,
      CROSS,
      RING,
      SUN,
      WAVE,
      Y,
      BRACKETS,
      HIT,
      ARC;
   }
}
