package dev.nova.client.autobuild;

import net.minecraft.text.Text;

public final class MaterialTotals {
   private MaterialTotals() {
   }

   public static void A(String var0) {
      if (var0 == null) {
         var0 = "";
      }

      System.out.println("[AutoBuild] " + var0);
   }

   public static void A(Text var0) {
      if (var0 != null) {
         System.out.println("[AutoBuild] " + var0);
      }
   }

   public static void B(String var0) {
      if (var0 == null) {
         var0 = "";
      }

      System.out.println(var0);
   }
}
