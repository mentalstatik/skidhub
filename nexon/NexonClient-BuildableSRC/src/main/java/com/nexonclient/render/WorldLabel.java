package com.nexonclient.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

public final class WorldLabel {
   private static final int FULL_BRIGHT = 15728880;

   private WorldLabel() {
   }

   public static void draw(
      WorldRenderContext context,
      double x,
      double y,
      double z,
      Text big,
      Text small,
      int bigColor,
      int smallColor,
      int background,
      float size,
      boolean throughWalls
   ) {
      MinecraftClient mc = MinecraftClient.getInstance();
      Camera camera = mc.gameRenderer.getCamera();
      Vec3d cam = camera.getCameraPos();
      TextRenderer font = mc.textRenderer;
      TextLayerType layer = throughWalls ? TextLayerType.SEE_THROUGH : TextLayerType.NORMAL;
      double dist = Math.sqrt(cam.squaredDistanceTo(x, y, z));
      float k = 0.025F * size * (float)Math.max(1.0, dist / 10.0);
      MatrixStack matrices = context.matrices();
      matrices.push();
      matrices.translate(x - cam.x, y - cam.y, z - cam.z);
      matrices.multiply(camera.getRotation());
      matrices.scale(k, -k, k);
      float bigScale = 1.6F;
      float smallScale = 0.8F;
      float bw = font.getWidth(big) * bigScale;
      float sw = small == null ? 0.0F : font.getWidth(small) * smallScale;
      float w = Math.max(bw, sw) + 14.0F;
      float h = small == null ? 20.0F : 28.0F;
      float left = -w / 2.0F;
      float top = -h / 2.0F;
      rounded(context, matrices, font, left, top, w, h, background, layer);
      matrices.push();
      matrices.translate(-bw / 2.0F, top + 4.0F, 0.0F);
      matrices.scale(bigScale, bigScale, 1.0F);
      context.commandQueue().submitText(matrices, 0.0F, 0.0F, big.asOrderedText(), false, layer, 15728880, bigColor, 0, 0);
      matrices.pop();
      if (small != null) {
         matrices.push();
         matrices.translate(-sw / 2.0F, top + 19.0F, 0.0F);
         matrices.scale(smallScale, smallScale, 1.0F);
         context.commandQueue().submitText(matrices, 0.0F, 0.0F, small.asOrderedText(), false, layer, 15728880, smallColor, 0, 0);
         matrices.pop();
      }

      matrices.pop();
   }

   public static void rounded(
      WorldRenderContext context, MatrixStack matrices, TextRenderer font, float x, float y, float w, float h, int color, TextLayerType layer
   ) {
      panel(context, matrices, font, x, y + 1.0F, w, h - 2.0F, color, layer);
      panel(context, matrices, font, x + 1.0F, y, w - 2.0F, 1.0F, color, layer);
      panel(context, matrices, font, x + 1.0F, y + h - 1.0F, w - 2.0F, 1.0F, color, layer);
   }

   private static void panel(
      WorldRenderContext context, MatrixStack matrices, TextRenderer font, float x, float y, float w, float h, int color, TextLayerType layer
   ) {
      if (color >>> 24 != 0 && !(w <= 0.0F) && !(h <= 0.0F)) {
         String blank = "    ";
         int bw = font.getWidth(blank) + 2;
         matrices.push();
         matrices.translate(x, y, 0.0F);
         matrices.scale(w / bw, h / 10.0F, 1.0F);
         context.commandQueue().submitText(matrices, 1.0F, 1.0F, Text.literal(blank).asOrderedText(), false, layer, 15728880, 16777215, color, 0);
         matrices.pop();
      }
   }
}
