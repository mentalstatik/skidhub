package com.nexonclient.util;

public final class TpsTracker {
   private static long lastTimePacket = -1L;
   private static float smoothedTps = 20.0F;

   private TpsTracker() {
   }

   public static void onTimePacket() {
      long now = System.nanoTime();
      if (lastTimePacket < 0L) {
         lastTimePacket = now;
      } else {
         double intervalSeconds = (now - lastTimePacket) / 1.0E9;
         lastTimePacket = now;
         if (!(intervalSeconds <= 0.0) && !(intervalSeconds > 10.0)) {
            float tps = (float)(20.0 / intervalSeconds);
            smoothedTps = smoothedTps * 0.7F + tps * 0.3F;
         }
      }
   }

   public static void reset() {
      lastTimePacket = -1L;
      smoothedTps = 20.0F;
   }

   public static float get() {
      return smoothedTps;
   }
}
