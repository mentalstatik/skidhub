package com.nexonclient.util;

public final class Amounts {
   private Amounts() {
   }

   public static double parse(String input) {
      if (input == null) {
         return 0.0;
      } else {
         String s = input.trim();
         if (s.isEmpty()) {
            return 0.0;
         } else {
            boolean negative = s.startsWith("-");
            if (negative) {
               s = s.substring(1);
            }

            s = s.replace("$", "").replace("€", "").replace("£", "").replace(",", "");
            char last = s.charAt(s.length() - 1);
            double multiplier = 1.0;
            if (!Character.isDigit(last)) {
               char c = Character.toLowerCase(last);
               s = s.substring(0, s.length() - 1);
               switch (c) {
                  case 'b':
                     multiplier = 1.0E9;
                     break;
                  case 'k':
                     multiplier = 1000.0;
                     break;
                  case 'm':
                     multiplier = 1000000.0;
                     break;
                  case 'q':
                     multiplier = 1.0E15;
                     break;
                  case 't':
                     multiplier = 1.0E12;
                     break;
                  default:
                     multiplier = 1.0;
               }
            }

            try {
               double value = Double.parseDouble(s);
               return negative ? -value * multiplier : value * multiplier;
            } catch (NumberFormatException var8) {
               return 0.0;
            }
         }
      }
   }

   public static String shortForm(double value) {
      double abs = Math.abs(value);
      if (abs >= 1.0E15) {
         return trim(value / 1.0E15) + "q";
      } else if (abs >= 1.0E12) {
         return trim(value / 1.0E12) + "t";
      } else if (abs >= 1.0E9) {
         return trim(value / 1.0E9) + "b";
      } else if (abs >= 1000000.0) {
         return trim(value / 1000000.0) + "m";
      } else {
         return abs >= 1000.0 ? trim(value / 1000.0) + "k" : trim(value);
      }
   }

   public static String comma(double value) {
      long whole = (long)value;
      String sign = whole < 0L ? "-" : "";
      String digits = Long.toString(Math.abs(whole));
      StringBuilder sb = new StringBuilder();

      for (int i = 0; i < digits.length(); i++) {
         if (i > 0 && (digits.length() - i) % 3 == 0) {
            sb.append(',');
         }

         sb.append(digits.charAt(i));
      }

      return sign + sb;
   }

   public static String plain(double value) {
      return value == Math.floor(value) ? Long.toString((long)value) : String.valueOf(Math.round(value * 100.0) / 100.0);
   }

   public static String format(double value, String mode) {
      if ("comma".equals(mode)) {
         return comma(value);
      } else {
         return "plain".equals(mode) ? plain(value) : shortForm(value);
      }
   }

   private static String trim(double value) {
      return value == Math.floor(value) && !Double.isInfinite(value) ? Long.toString((long)value) : String.valueOf(Math.round(value * 100.0) / 100.0);
   }

   public static int[] lastNumberSpan(String text) {
      if (text == null) {
         return new int[]{-1, -1};
      } else {
         int end = -1;
         int start = -1;

         for (int i = text.length() - 1; i >= 0; i--) {
            char c = text.charAt(i);
            if (!Character.isDigit(c) && c != '.' && c != ',' && c != 'k' && c != 'm' && c != 'b' && c != 't' && c != 'K' && c != 'M' && c != 'B' && c != 'T') {
               if (end >= 0) {
                  break;
               }
            } else {
               if (end < 0) {
                  end = i;
               }

               start = i;
            }
         }

         return end < 0 ? new int[]{-1, -1} : new int[]{start, end + 1};
      }
   }

   public static int[] valueSpan(String text) {
      return lastNumberSpan(text);
   }

   public static String replaceNumber(String text, String replacement) {
      int[] span = lastNumberSpan(text);
      if (span[0] >= 0 && text != null) {
         return text.substring(0, span[0]) + replacement + text.substring(span[1]);
      } else {
         return text == null ? replacement : text;
      }
   }

   public static String replaceValue(String text, String replacement) {
      return replaceNumber(text, replacement);
   }
}
