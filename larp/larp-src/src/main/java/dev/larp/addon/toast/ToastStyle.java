package dev.larp.addon.toast;

import dev.larp.addon.scan.Suspect;

public final class ToastStyle {
   public static final double PLATE_SIZE = 48.0;
   public static final double IMAGE_INSET = 0.25;
   public static final double RIM_WIDTH = 0.12;
   public static final double BEACON_HEIGHT = 1.0;

   public ToastStyle() {
   }

   public static int imageAlpha(double[] var0, double var1, double var3, double var5, double var7) {
      double var18 = var0[0];
      double var20 = var0[0];
      double var22 = var0[1];
      double var24 = var0[1];

      for (int var26 = 2; var26 < 8; var26 += 2) {
         var18 = Math.min(var18, var0[var26]);
         var20 = Math.max(var20, var0[var26]);
         int var127 = var26 + 1;
         var22 = Math.min(var22, var0[var127]);
         int var129 = var26 + 1;
         var24 = Math.max(var24, var0[var129]);
      }

      double var88 = Math.max(var18 - var3, var3 - var20);
      double var158 = Math.max(0.0, var88);
      double var94 = Math.max(var22 - var7, var7 - var24);
      double var27 = Math.max(0.0, var94);
      double var29 = var5 - var1;
      double var108 = Math.floor(Math.sqrt(var158 * var158 + var29 * var29 + var27 * var27));
      int var111 = (int)Math.min(11.0, var108) * 10;
      int var85 = 145 + var111;
      return Math.max(155, var85);
   }

   public static String toastSubtitle(boolean var0) {
      return var0 ? "high suspicion" : "";
   }

   public static void imageCorners(Suspect var0, double var1, double[] var3) {
      double var12 = Math.cos(var0.angle);
      double var14 = Math.sin(var0.angle);
      double var82 = Math.max(var1, 1.0);
      double var20 = 47.5 / var82;
      double var22 = var1 * var20 * 0.5;
      double var24 = 1.0 * var20 * 0.5;

      for (int var26 = 0; var26 < 4; var26++) {
         double var73;
         if (var26 != 0 && var26 != 3) {
            var73 = var22;
         } else {
            var73 = -var22;
         }

         double var69;
         if (var26 < 2) {
            var69 = -var24;
         } else {
            var69 = var24;
         }

         int var78 = var26 * 2;
         double var98 = var0.centerX() + var12 * var73 + var14 * var69;
         var3[var78] = var98;
         int var81 = var26 * 2 + 1;
         double var107 = var0.centerZ() - var14 * var73 + var12 * var69;
         var3[var81] = var107;
      }
   }

   public static String toastTitle() {
      return "chunk found!";
   }
}
