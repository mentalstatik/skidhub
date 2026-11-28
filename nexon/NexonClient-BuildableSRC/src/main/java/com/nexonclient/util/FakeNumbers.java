package com.nexonclient.util;

public final class FakeNumbers {
   private FakeNumbers() {
   }

   public static Double parseAmount(String s) {
      if (s == null) {
         return null;
      } else {
         s = s.replace(",", "").replace("$", "").trim();
         if (s.isEmpty()) {
            return null;
         } else {
            double mult = switch (Character.toLowerCase(s.charAt(s.length() - 1))) {
               case 'b' -> 1.0E9;
               case 'k' -> 1000.0;
               case 'm' -> 1000000.0;
               case 't' -> 1.0E12;
               default -> 1.0;
            };
            if (mult != 1.0) {
               s = s.substring(0, s.length() - 1);
            }

            try {
               return Double.parseDouble(s) * mult;
            } catch (NumberFormatException var4) {
               return null;
            }
         }
      }
   }

   public static String formatAmount(double v) {
      boolean neg = v < 0.0;
      v = Math.abs(v);
      String out;
      if (v < 1000.0) {
         out = trimNumber(v);
      } else {
         String[] suffixes = new String[]{"", "K", "M", "B", "T"};

         int idx;
         for (idx = 0; v >= 1000.0 && idx < suffixes.length - 1; idx++) {
            v /= 1000.0;
         }

         out = trimNumber(v) + suffixes[idx];
      }

      return neg ? "-" + out : out;
   }

   public static double displayStep(double v) {
      double unit = 1.0;
      v = Math.abs(v);

      while (v / unit >= 1000.0 && unit < 1.0E12) {
         unit *= 1000.0;
      }

      return unit / 10.0;
   }

   private static String trimNumber(double v) {
      if (!Double.isInfinite(v) && !Double.isNaN(v)) {
         double r = Math.round(v * 10.0) / 10.0;
         return r == Math.floor(r) ? String.valueOf((long)r) : String.valueOf(r);
      } else {
         return String.valueOf(v);
      }
   }
}
