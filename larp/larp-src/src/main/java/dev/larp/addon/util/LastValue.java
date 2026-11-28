package dev.larp.addon.util;

public final class LastValue {
   private static volatile String last;

   private LastValue() {
   }

   public static String last() {
      return last;
   }

   public static void set(String var0) {
      last = var0;
   }
}
