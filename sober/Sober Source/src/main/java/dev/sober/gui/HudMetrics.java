package dev.sober.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;

public final class HudMetrics {
   private static double lastX;
   private static double lastZ;
   private static boolean hasPosition;
   private static double bps;
   private static long lastPacketNanos;
   private static long lastServerTick;
   private static double tps = 20.0;
   private static boolean hasTps;

   private HudMetrics() {
   }

   public static void tick(MinecraftClient client) {
      if (client.player != null && client.world != null) {
         double x = client.player.getX();
         double z = client.player.getZ();
         if (hasPosition) {
            double distance = Math.hypot(x - lastX, z - lastZ);
            if (distance < 8.0) {
               bps = bps + (distance * 20.0 - bps) * 0.25;
            } else {
               bps = 0.0;
            }
         }

         lastX = x;
         lastZ = z;
         hasPosition = true;
      } else {
         hasPosition = false;
         bps = 0.0;
      }
   }

   public static void onWorldTimeUpdate(WorldTimeUpdateS2CPacket packet) {
      long now = System.nanoTime();
      long ticks = packet.time();
      if (lastPacketNanos != 0L && ticks > lastServerTick) {
         double elapsed = (now - lastPacketNanos) / 1.0E9;
         if (elapsed > 0.1 && elapsed < 10.0) {
            double sample = Math.max(0.0, Math.min(20.0, (ticks - lastServerTick) / elapsed));
            tps = hasTps ? tps * 0.7 + sample * 0.3 : sample;
            hasTps = true;
         }
      }

      lastPacketNanos = now;
      lastServerTick = ticks;
   }

   public static void reset() {
      hasPosition = false;
      bps = 0.0;
      lastPacketNanos = 0L;
      hasTps = false;
      tps = 20.0;
   }

   public static double bps() {
      return bps;
   }

   public static double tps() {
      return tps;
   }

   public static boolean hasTps() {
      return hasTps && System.nanoTime() - lastPacketNanos < 5000000000L;
   }
}
