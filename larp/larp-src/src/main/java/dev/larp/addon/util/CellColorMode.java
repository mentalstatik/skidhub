package dev.larp.addon.util;

public enum CellColorMode {
   A("region"),
   B("basefinding");

   private final String label;

   private CellColorMode(String var3) {
      this.label = var3;
   }

   @Override
   public String toString() {
      return this.label;
   }

   public static CellColorMode parse(String var0) {
      if (!"a".equalsIgnoreCase(var0) && !"region".equalsIgnoreCase(var0)) {
         return !"b".equalsIgnoreCase(var0) && !"basefinding".equalsIgnoreCase(var0) ? null : B;
      } else {
         return A;
      }
   }
}
