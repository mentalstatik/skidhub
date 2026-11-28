package dev.larp.addon.hud;

import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

public final class HudDraw {
   private HudDraw() {
   }

   public static void fill(HudRenderer var0, double var1, double var3, double var5, double var7, double var9, Color var11) {
      double var77 = Math.min(var5, var7) / 2.0;
      double var30 = Math.min(var9, var77);
      if (var30 <= 0.0) {
         var0.quad(var1, var3, var5, var7, var11);
      } else {
         double var81 = var3 + var30;
         double var191 = var30 * 2.0;
         double var167 = var7 - var191;
         var0.quad(var1, var81, var5, var167, var11);
         double var47 = var1 + var30;
         double var171 = var30 * 2.0;
         double var135 = var5 - var171;
         var0.quad(var47, var3, var135, var30, var11);
         double var51 = var1 + var30;
         double var93 = var3 + var7 - var30;
         double var177 = var30 * 2.0;
         double var143 = var5 - var177;
         var0.quad(var51, var93, var143, var30, var11);
         double var55 = var1 + var30;
         double var99 = var3 + var30;
         corner(var0, var55, var99, var30, 180.0, var11);
         double var61 = var1 + var5 - var30;
         double var107 = var3 + var30;
         corner(var0, var61, var107, var30, 270.0, var11);
         double var67 = var1 + var5 - var30;
         double var117 = var3 + var7 - var30;
         corner(var0, var67, var117, var30, 0.0, var11);
         double var71 = var1 + var30;
         double var125 = var3 + var7 - var30;
         corner(var0, var71, var125, var30, 90.0, var11);
      }
   }

   public static void dot(HudRenderer var0, double var1, double var3, double var5, Color var7) {
      double var25 = Math.toRadians(360.0) / 12.0;

      for (int var27 = 0; var27 < 12; var27++) {
         double var28 = var25 * var27;
         double var30 = var25 * (var27 + 1);
         double var66 = Math.cos(var30) * var5;
         double var62 = var1 + var66;
         double var76 = Math.sin(var30) * var5;
         double var70 = var3 + var76;
         double var86 = Math.cos(var28) * var5;
         double var80 = var1 + var86;
         double var96 = Math.sin(var28) * var5;
         double var90 = var3 + var96;
         var0.triangle(var1, var3, var62, var70, var80, var90, var7);
      }
   }

   private static void corner(HudRenderer var0, double var1, double var3, double var5, double var7, Color var9) {
      double var29 = Math.toRadians(var7);
      double var31 = Math.toRadians(90.0) / 4.0;

      for (int var33 = 0; var33 < 4; var33++) {
         double var34 = var29 + var31 * var33;
         double var36 = var29 + var31 * (var33 + 1);
         double var79 = Math.cos(var36) * var5;
         double var75 = var1 + var79;
         double var89 = Math.sin(var36) * var5;
         double var83 = var3 + var89;
         double var99 = Math.cos(var34) * var5;
         double var93 = var1 + var99;
         double var109 = Math.sin(var34) * var5;
         double var103 = var3 + var109;
         var0.triangle(var1, var3, var75, var83, var93, var103, var9);
      }
   }
}
