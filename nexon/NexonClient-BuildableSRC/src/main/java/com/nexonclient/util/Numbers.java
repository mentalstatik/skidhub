package com.nexonclient.util;

public final class Numbers {
   private Numbers() {
   }

   public static Double parseAmount(String s) {
      if (s == null) {
         return null;
      } else {
         s = s.replace(",", "").replace("$", "").trim();
         if (s.isEmpty()) {
            return null;
         } else {
            double multiplier = 1.0;
            char lastChar = Character.toLowerCase(s.charAt(s.length() - 1));
            switch (lastChar) {
               case 'b':
                  multiplier = 1.0E9;
                  break;
               case 'k':
                  multiplier = 1000.0;
                  break;
               case 'm':
                  multiplier = 1000000.0;
                  break;
               case 't':
                  multiplier = 1.0E12;
            }

            if (multiplier != 1.0) {
               s = s.substring(0, s.length() - 1);
            }

            try {
               return Double.parseDouble(s) * multiplier;
            } catch (NumberFormatException var5) {
               return null;
            }
         }
      }
   }

   public static String formatAmount(double d) {
      boolean negative = d < 0.0;
      d = Math.abs(d);
      String[] suffixes = new String[]{"", "K", "M", "B", "T"};
      String result;
      if (d < 1000.0) {
         result = trimNumber(d);
      } else {
         int index;
         for (index = 0; d >= 1000.0 && index < suffixes.length - 1; index++) {
            d /= 1000.0;
         }

         result = trimNumber(d) + suffixes[index];
      }

      return negative ? "-" + result : result;
   }

   private static String trimNumber(double d) {
      if (!Double.isInfinite(d) && !Double.isNaN(d)) {
         double rounded = Math.round(d * 10.0) / 10.0;
         return rounded == Math.floor(rounded) ? String.valueOf((long)rounded) : String.valueOf(rounded);
      } else {
         return String.valueOf(d);
      }
   }

   public static double displayStep(double v) {
      if (v <= 0.0) {
         return 1.0;
      } else {
         double log = Math.log10(v);
         double step = Math.pow(10.0, Math.floor(log)) / 1000.0;
         return Math.max(step, 1.0);
      }
   }
}
