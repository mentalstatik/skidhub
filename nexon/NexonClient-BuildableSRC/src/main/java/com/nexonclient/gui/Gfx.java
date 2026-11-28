package com.nexonclient.gui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D.Double;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public final class Gfx {
   public static float alpha = 1.0F;
   public static float uiScale = 1.0F;
   private static final Map<String, Gfx.Tex> CACHE = new HashMap<>();
   private static boolean texturesBroken;
   private static final int NEW_TEXTURES_PER_FRAME = 3;
   private static int builtThisFrame;

   private Gfx() {
   }

   public static float scale() {
      Window window = MinecraftClient.getInstance().getWindow();
      return Math.max(1.0F, (float)window.getFramebufferWidth() / Math.max(1, window.getScaledWidth())) * uiScale;
   }

   public static int fade(int argb) {
      if (alpha >= 1.0F) {
         return argb;
      } else {
         int a = Math.round((argb >>> 24 & 0xFF) * Math.max(0.0F, alpha));
         return a << 24 | argb & 16777215;
      }
   }

   public static int hairline() {
      return Math.max(1, (int)Math.floor(scale() * 0.75F));
   }

   public static void fill(DrawContext ctx, float x1, float y1, float x2, float y2, int color) {
      int c = fade(color);
      if (c >>> 24 != 0 && !(x2 <= x1) && !(y2 <= y1)) {
         float s = scale();
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         m.scale(1.0F / s, 1.0F / s);
         ctx.fill(Math.round(x1 * s), Math.round(y1 * s), Math.round(x2 * s), Math.round(y2 * s), c);
         m.popMatrix();
      }
   }

   public static void hLine(DrawContext ctx, float x1, float x2, float y, int color) {
      int c = fade(color);
      if (c >>> 24 != 0) {
         float s = scale();
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         m.scale(1.0F / s, 1.0F / s);
         int py = Math.round(y * s);
         ctx.fill(Math.round(x1 * s), py, Math.round(x2 * s), py + hairline(), c);
         m.popMatrix();
      }
   }

   public static void vLine(DrawContext ctx, float x, float y1, float y2, int color) {
      int c = fade(color);
      if (c >>> 24 != 0) {
         float s = scale();
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         m.scale(1.0F / s, 1.0F / s);
         int px = Math.round(x * s);
         ctx.fill(px, Math.round(y1 * s), px + hairline(), Math.round(y2 * s), c);
         m.popMatrix();
      }
   }

   public static void roundRect(DrawContext ctx, float x, float y, float w, float h, float radius, int color) {
      int c = fade(color);
      if (c >>> 24 != 0 && !(w <= 0.0F) && !(h <= 0.0F)) {
         float s = scale();
         int px = Math.round(x * s);
         int py = Math.round(y * s);
         int pw = Math.round((x + w) * s) - px;
         int ph = Math.round((y + h) * s) - py;
         int r = Math.min(Math.round(radius * s), Math.min(pw, ph) / 2);
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         m.scale(1.0F / s, 1.0F / s);
         Gfx.Tex disc = r > 0 ? disc(r) : null;
         if (disc == null) {
            ctx.fill(px, py, px + pw, py + ph, c);
         } else {
            blit(ctx, disc, px, py, 0, 0, r, r, c);
            blit(ctx, disc, px + pw - r, py, r, 0, r, r, c);
            blit(ctx, disc, px, py + ph - r, 0, r, r, r, c);
            blit(ctx, disc, px + pw - r, py + ph - r, r, r, r, r, c);
            ctx.fill(px + r, py, px + pw - r, py + ph, c);
            ctx.fill(px, py + r, px + r, py + ph - r, c);
            ctx.fill(px + pw - r, py + r, px + pw, py + ph - r, c);
         }

         m.popMatrix();
      }
   }

   public static void roundOutline(DrawContext ctx, float x, float y, float w, float h, float radius, int color) {
      int c = fade(color);
      if (c >>> 24 != 0 && !(w <= 0.0F) && !(h <= 0.0F)) {
         float s = scale();
         int t = hairline();
         int px = Math.round(x * s);
         int py = Math.round(y * s);
         int pw = Math.round((x + w) * s) - px;
         int ph = Math.round((y + h) * s) - py;
         int r = Math.max(t, Math.min(Math.round(radius * s), Math.min(pw, ph) / 2));
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         m.scale(1.0F / s, 1.0F / s);
         Gfx.Tex ring = ring(r, t);
         if (ring != null) {
            blit(ctx, ring, px, py, 0, 0, r, r, c);
            blit(ctx, ring, px + pw - r, py, r, 0, r, r, c);
            blit(ctx, ring, px, py + ph - r, 0, r, r, r, c);
            blit(ctx, ring, px + pw - r, py + ph - r, r, r, r, r, c);
         }

         int cr = ring != null ? r : 0;
         ctx.fill(px + cr, py, px + pw - cr, py + t, c);
         ctx.fill(px + cr, py + ph - t, px + pw - cr, py + ph, c);
         ctx.fill(px, py + cr, px + t, py + ph - cr, c);
         ctx.fill(px + pw - t, py + cr, px + pw, py + ph - cr, c);
         m.popMatrix();
      }
   }

   public static void circle(DrawContext ctx, float cx, float cy, float radius, int color) {
      if (radius * scale() <= 24.0F) {
         roundRect(ctx, cx - radius, cy - radius, radius * 2.0F, radius * 2.0F, radius, color);
      } else {
         int c = fade(color);
         if (c >>> 24 != 0) {
            Gfx.Tex big = disc(64);
            if (big != null) {
               Matrix3x2fStack m = ctx.getMatrices();
               m.pushMatrix();
               m.translate(cx - radius, cy - radius);
               m.scale(radius / 64.0F, radius / 64.0F);
               blit(ctx, big, 0, 0, 0, 0, 128, 128, c);
               m.popMatrix();
            }
         }
      }
   }

   static void icon(DrawContext ctx, String name, float x, float y, float size, float rotationDeg, int color, Consumer<Graphics2D> painter) {
      int c = fade(color);
      if (c >>> 24 != 0 && !(size <= 0.0F)) {
         float s = scale();
         int p = Math.max(4, Math.round(size * s));
         int bucket = (p + 3) / 4 * 4;
         Gfx.Tex tex = texture("icon_" + name + "_" + bucket, bucket, bucket, g -> {
            g.scale(bucket / 32.0, bucket / 32.0);
            painter.accept(g);
         });
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         if (rotationDeg != 0.0F) {
            m.translate(x + size / 2.0F, y + size / 2.0F);
            m.rotate((float)Math.toRadians(rotationDeg));
            m.translate(-(x + size / 2.0F), -(y + size / 2.0F));
         }

         m.scale(1.0F / s, 1.0F / s);
         int px = Math.round(x * s);
         int py = Math.round(y * s);
         if (tex != null) {
            if (bucket != p) {
               m.translate(px, py);
               m.scale((float)p / bucket, (float)p / bucket);
               blit(ctx, tex, 0, 0, 0, 0, bucket, bucket, c);
            } else {
               blit(ctx, tex, px, py, 0, 0, p, p, c);
            }
         } else if (texturesBroken) {
            ctx.fill(px + p / 4, py + p / 4, px + p - p / 4, py + p - p / 4, c);
         }

         m.popMatrix();
      }
   }

   public static void image(DrawContext ctx, String key, float x, float y, float w, float h, int color, Gfx.Painter painter) {
      int c = fade(color);
      if (c >>> 24 != 0 && !(w <= 0.0F) && !(h <= 0.0F)) {
         float s = scale();
         int pw = Math.max(1, Math.round(w * s));
         int ph = Math.max(1, Math.round(h * s));
         Gfx.Tex tex = texture(key + "_" + pw + "x" + ph, pw, ph, g -> painter.paint(g, pw, ph));
         if (tex != null) {
            Matrix3x2fStack m = ctx.getMatrices();
            m.pushMatrix();
            m.scale(1.0F / s, 1.0F / s);
            blit(ctx, tex, Math.round(x * s), Math.round(y * s), 0, 0, pw, ph, c);
            m.popMatrix();
         }
      }
   }

   private static void blit(DrawContext ctx, Gfx.Tex t, int x, int y, int u, int v, int w, int h, int color) {
      ctx.drawTexture(RenderPipelines.GUI_TEXTURED, t.id(), x, y, u, v, w, h, t.w(), t.h(), color);
   }

   private static Gfx.Tex disc(int r) {
      return texture("disc_" + r, r * 2, r * 2, g -> g.fill(new Double(0.0, 0.0, r * 2, r * 2)));
   }

   private static Gfx.Tex ring(int r, int t) {
      return texture("ring_" + r + "_" + t, r * 2, r * 2, g -> {
         Area area = new Area(new Double(0.0, 0.0, r * 2, r * 2));
         area.subtract(new Area(new Double(t, t, r * 2 - t * 2, r * 2 - t * 2)));
         g.fill(area);
      });
   }

   public static void beginFrame() {
      builtThisFrame = 0;
   }

   private static Gfx.Tex texture(String key, int w, int h, Consumer<Graphics2D> painter) {
      Gfx.Tex cached = CACHE.get(key);
      if (cached != null || texturesBroken) {
         return cached;
      } else if (builtThisFrame >= 3) {
         return null;
      } else {
         builtThisFrame++;

         try {
            BufferedImage img = new BufferedImage(w, h, 2);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g.setColor(Color.WHITE);
            g.setStroke(new BasicStroke(2.4F, 1, 1));
            painter.accept(g);
            g.dispose();
            NativeImage image = new NativeImage(w, h, false);
            int[] pixels = img.getRGB(0, 0, w, h, null, 0, w);

            for (int y = 0; y < h; y++) {
               for (int x = 0; x < w; x++) {
                  image.setColorArgb(x, y, pixels[y * w + x]);
               }
            }

            Identifier id = Identifier.of("nexonclient", "gfx/" + key);
            MinecraftClient.getInstance().getTextureManager().registerTexture(id, new NativeImageBackedTexture(() -> "nexonclient_" + key, image));
            Gfx.Tex tex = new Gfx.Tex(id, w, h);
            CACHE.put(key, tex);
            return tex;
         } catch (Throwable var11) {
            texturesBroken = true;
            System.out.println("[Nexon Client] Smooth GUI textures unavailable, using plain shapes: " + var11);
            return null;
         }
      }
   }

   public interface Painter {
      void paint(Graphics2D var1, int var2, int var3);
   }

   private record Tex(Identifier id, int w, int h) {
   }
}
