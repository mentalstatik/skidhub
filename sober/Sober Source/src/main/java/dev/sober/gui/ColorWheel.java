package dev.sober.gui;

import dev.sober.render.Color;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;

public final class ColorWheel {
   private static final Identifier TEXTURE = Identifier.of("sober", "dynamic/color_wheel");
   private static final int SIZE = 256;
   private static boolean created;

   private ColorWheel() {
   }

   private static void ensureCreated() {
      if (!created) {
         created = true;
         NativeImage image = new NativeImage(256, 256, false);
         float center = 128.0F;
         float radius = 126.0F;

         for (int x = 0; x < 256; x++) {
            for (int y = 0; y < 256; y++) {
               float dx = x + 0.5F - center;
               float dy = y + 0.5F - center;
               float distance = (float)Math.sqrt(dx * dx + dy * dy);
               if (distance > radius + 1.5F) {
                  image.setColorArgb(x, y, 0);
               } else {
                  float hue = (float)((Math.atan2(dy, dx) / (Math.PI * 2) + 1.0) % 1.0);
                  float saturation = Math.min(1.0F, distance / radius);
                  float edge = Math.max(0.0F, Math.min(1.0F, (radius + 1.5F - distance) / 2.0F));
                  Color color = Color.fromHsv(hue, saturation, 1.0F, Math.round(255.0F * edge));
                  image.setColorArgb(x, y, color.packed());
               }
            }
         }

         Smooth.register(TEXTURE, image);
      }
   }

   public static void draw(DrawContext context, int x, int y, int size, float brightness, float alpha) {
      ensureCreated();
      int v = Math.round(255.0F * Math.max(0.15F, brightness));
      int tint = Math.round(255.0F * alpha) << 24 | v << 16 | v << 8 | v;
      context.drawTexture(RenderPipelines.GUI_TEXTURED, TEXTURE, x, y, 0.0F, 0.0F, size, size, 256, 256, 256, 256, tint);
   }

   public static float[] pick(double mouseX, double mouseY, int x, int y, int size) {
      double radius = size / 2.0;
      double dx = mouseX - (x + radius);
      double dy = mouseY - (y + radius);
      double distance = Math.min(radius, Math.sqrt(dx * dx + dy * dy));
      float hue = (float)((Math.atan2(dy, dx) / (Math.PI * 2) + 1.0) % 1.0);
      float saturation = (float)(distance / radius);
      return new float[]{hue, saturation};
   }
}
