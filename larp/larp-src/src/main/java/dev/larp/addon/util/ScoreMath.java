package dev.larp.addon.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class ScoreMath {
   private ScoreMath() {
   }

   public static boolean matches(int var0, boolean var1, int var2, int var3, int var4) {
      return var0 == 0 && var1 && var2 == 63 && var3 != 0 && (var3 & -64) == 0 && (var3 & var4) == var3;
   }

   public static int divisor(int var0) {
      int var5 = Math.min(10, var0);
      return Math.max(1, var5);
   }

   public static boolean visible(int var0, int var1, int var2) {
      return score(var0, var1) >= var2;
   }

   public static String label(int var0, int var1) {
      BigDecimal var10000 = BigDecimal.valueOf((long)Math.max(0, var0));
      BigDecimal var10001 = BigDecimal.valueOf((long)divisor(var1));
      RoundingMode var5 = RoundingMode.HALF_UP;
      return var10000.divide(var10001, 2, var5).stripTrailingZeros().toPlainString();
   }

   public static double score(int var0, int var1) {
      return (double)Math.max(0, var0) / divisor(var1);
   }
}
