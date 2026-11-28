package dev.nova.client.auth;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LicenseExpiryParser {
   private static final Pattern EXPIRY = Pattern.compile("\\\"expiry\\\"\\s*:\\s*\\\"?(\\d{1,19})\\\"?", 2);
   private static final Pattern TIME_LEFT = Pattern.compile("\\\"timeleft\\\"\\s*:\\s*\\\"?(\\d{1,19})\\\"?", 2);

   private LicenseExpiryParser() {
   }

   public static long A(String var0) {
      String var1 = var0 == null ? "" : var0;
      long var2 = System.currentTimeMillis();
      long var4 = 0L;
      Matcher var6 = EXPIRY.matcher(var1);

      while (var6.find()) {
         long var7 = epochMillis(var6.group(1));
         if (var7 > var2 && var7 <= var2 + 315360000000L && var7 > var4) {
            var4 = var7;
         }
      }

      if (var4 > 0L) {
         return var4;
      }

      long var14 = 0L;
      Matcher var9 = TIME_LEFT.matcher(var1);

      while (var9.find()) {
         try {
            long var10 = Long.parseLong(var9.group(1));
            if (var10 > var14 && var10 <= 315360000L) {
               var14 = var10;
            }
         } catch (NumberFormatException var13) {
         }
      }

      if (var14 <= 0L) {
         return 0L;
      }

      try {
         return Math.addExact(var2, Math.multiplyExact(var14, 1000L));
      } catch (ArithmeticException var12) {
         return 0L;
      }
   }

   private static long epochMillis(String var0) {
      try {
         long var1 = Long.parseLong(var0);
         return var1 < 100000000000L ? Math.multiplyExact(var1, 1000L) : var1;
      } catch (NumberFormatException | ArithmeticException var3) {
         return 0L;
      }
   }
}
