package dev.sober.gui;

import dev.sober.util.TracerEngine;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;

public final class WorldLabel {
   private static final int PRIMARY = -1;
   private static final int SECONDARY = -1315861;
   private static final float MAIN_PX = 17.0F;
   private static final float SMALL_PX = 14.0F;

   private WorldLabel() {
   }

   public static float[] project(MinecraftClient mc, Vec3d world, float screenW, float screenH) {
      Camera camera = mc.gameRenderer.getCamera();
      if (camera != null && camera.isReady() && TracerEngine.isInFront(camera, world)) {
         Vec3d ndc = mc.gameRenderer.project(world);
         if (Double.isFinite(ndc.x) && Double.isFinite(ndc.y)) {
            float x = (float)(ndc.x + 1.0) * 0.5F * screenW;
            float y = (float)(1.0 - ndc.y) * 0.5F * screenH;
            return !(x < -200.0F) && !(x > screenW + 200.0F) && !(y < -100.0F) && !(y > screenH + 100.0F) ? new float[]{x, y} : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void drawText(OverlayCanvas canvas, float cx, float bottom, String primary, String secondary, float alpha) {
      float gap = 6.0F;
      float mainWidth = OverlayCanvas.textWidth(primary, 17.0F);
      float smallWidth = secondary == null ? 0.0F : OverlayCanvas.textWidth(secondary, 14.0F);
      float x = Math.round(cx - (mainWidth + (secondary == null ? 0.0F : gap + smallWidth)) * 0.5F);
      float y = Math.round(bottom - 5.0F - 17.0F);
      canvas.addText(17.0F, x, y, fade(-1, alpha), primary, true);
      if (secondary != null) {
         canvas.addText(14.0F, Math.round(x + mainWidth + gap), y + 2.4F, fade(-1315861, alpha), secondary, true);
      }
   }

   private static int fade(int abgr, float alpha) {
      int a = Math.round((abgr >>> 24) * Math.max(0.0F, Math.min(1.0F, alpha)));
      return a << 24 | abgr & 16777215;
   }
}
