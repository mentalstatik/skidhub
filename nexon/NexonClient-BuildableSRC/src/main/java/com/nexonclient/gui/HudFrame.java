package com.nexonclient.gui;

import net.minecraft.client.MinecraftClient;

public final class HudFrame {
   private static long last;

   private HudFrame() {
   }

   public static float begin() {
      long now = System.nanoTime();
      float dt = last == 0L ? 0.016F : Math.min(0.1F, (float)(now - last) / 1.0E9F);
      last = now;
      if (!(MinecraftClient.getInstance().currentScreen instanceof NexonScreen)) {
         UiSettings.tick(dt);
      }

      Gfx.beginFrame();
      Gfx.alpha = 1.0F;
      return dt;
   }
}
