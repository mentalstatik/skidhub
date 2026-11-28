package com.nexonclient.gui;

import com.nexonclient.util.Colors;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;

public final class HudStyle {
   private static final Map<String, float[]> ANIMS = new HashMap<>();
   private static long lastNanos;
   private static float dt = 0.016F;

   private HudStyle() {
   }

   public static void frame() {
      long now = System.nanoTime();
      if (now - lastNanos > 2000000L) {
         dt = lastNanos == 0L ? 0.016F : Math.min(0.1F, (float)(now - lastNanos) / 1.0E9F);
         lastNanos = now;
      }
   }

   public static float dt() {
      return dt;
   }

   public static float anim(String key, float target, float speed) {
      float[] v = ANIMS.computeIfAbsent(key, k -> new float[]{target});
      v[0] = Ui.approach(v[0], target, dt, speed);
      return v[0];
   }

   public static int accent() {
      return Ui.ACCENT;
   }

   public static int panelColor(float opacity) {
      return Colors.withAlpha(Ui.PANEL_BASE, opacity);
   }

   public static void panel(DrawContext ctx, float x, float y, float w, float h, float r, float opacity) {
      glass(ctx, x, y, w, h, r, opacity, false);
   }

   public static void glass(DrawContext ctx, float x, float y, float w, float h, float r, float opacity, boolean shadow) {
      Glass.frosted(ctx, x, y, w, h, r, opacity, shadow);
   }

   public static float clamp(float v, float size, float screen) {
      return Math.max(2.0F, Math.min(screen - size - 2.0F, v));
   }
}
