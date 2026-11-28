package dev.sober.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

final class CleanBackdrop {
   private static final Identifier ID = Identifier.of("sober", "dynamic/clean_backdrop");
   private static int builtW;
   private static int builtH;

   private CleanBackdrop() {
   }

   static void draw(DrawContext context, float opacity) {
      if (!(opacity <= 0.002F)) {
         Window window = MinecraftClient.getInstance().getWindow();
         int w = Math.max(1, window.getFramebufferWidth());
         int h = Math.max(1, window.getFramebufferHeight());
         if (w != builtW || h != builtH) {
            build(w, h);
         }

         float ratio = (float)h / Math.max(1, window.getScaledHeight());
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.identity();
         matrices.scale(1.0F / ratio, 1.0F / ratio);
         context.drawTexture(RenderPipelines.GUI_TEXTURED, ID, 0, 0, 0.0F, 0.0F, w, h, w, h, w, h, MenuKit.alpha(-1, opacity));
         matrices.popMatrix();
      }
   }

   private static void build(int w, int h) {
      NativeImage image = new NativeImage(w, h, false);
      float cx = w * 0.5F;
      float cy = h * 0.42F;
      float sx = 1.0F / (w * 0.7F);
      float sy = 1.0F / (h * 0.85F);
      int seed = -1640531527;

      for (int y = 0; y < h; y++) {
         float dy = (y - cy) * sy;

         for (int x = 0; x < w; x++) {
            float dx = (x - cx) * sx;
            float d = Math.min(1.0F, (float)Math.sqrt(dx * dx + dy * dy));
            float t = d * d * (3.0F - 2.0F * d);
            int var20 = seed ^ seed << 13;
            int var21 = var20 ^ var20 >>> 17;
            seed = var21 ^ var21 << 5;
            float n1 = (seed & 65535) / 65535.0F;
            float n2 = (seed >>> 16 & 65535) / 65535.0F;
            float noise = n1 + n2 - 1.0F;
            int r = clamp(Math.round(22.0F - 10.0F * t + noise));
            int g = clamp(Math.round(22.0F - 10.0F * t + noise));
            int b = clamp(Math.round(25.0F - 11.0F * t + noise));
            image.setColorArgb(x, y, 0xFF000000 | r << 16 | g << 8 | b);
         }
      }

      MinecraftClient.getInstance().getTextureManager().destroyTexture(ID);
      Smooth.register(ID, image);
      builtW = w;
      builtH = h;
   }

   private static int clamp(int v) {
      return Math.max(0, Math.min(255, v));
   }
}
