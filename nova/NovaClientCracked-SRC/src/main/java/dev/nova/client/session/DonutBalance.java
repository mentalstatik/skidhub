package dev.nova.client.session;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DonutBalance {
      private final BigDecimal amount;

      public BigDecimal amount() { return this.amount; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != DonutBalance.class) return false;
         DonutBalance other = (DonutBalance) candidate;
         return java.util.Objects.equals(this.amount, other.amount);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.amount);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("DonutBalance[");
         text.append("amount=").append((Object) this.amount);
         return text.append(']').toString();
      }

   private static final Pattern BALANCE_PATTERN = Pattern.compile("(?i)(\\$\\s*)?([0-9][0-9,]*(?:\\.[0-9]+)?)(?:\\s*([KMBT]))?(?![A-Za-z])");
   private static final BigDecimal MAX_BALANCE;

   public DonutBalance(BigDecimal amount) {
      if (amount != null && amount.signum() >= 0 && amount.compareTo(MAX_BALANCE) <= 0) {
         this.amount = amount.setScale(0, RoundingMode.HALF_UP);
      } else {
         IllegalArgumentException var2 = new IllegalArgumentException("Invalid DonutSMP balance");
         throw var2;
      }
   }

   public static Optional<DonutBalance> parse(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         Matcher var2 = BALANCE_PATTERN.matcher(var1);
         DonutBalance var3 = null;

         while (true) {
            DonutBalance var5;
            while (true) {
               boolean var6 = var2.find();
               if (!var6) {
                  return Optional.ofNullable(var3);
               }

               boolean var14;
               label45: {
                  String var7 = var2.group(1);
                  if (var7 == null) {
                     boolean var8 = containsBalanceLabel(var1);
                     if (!var8) {
                        boolean var9 = containsCustomFontGlyph(var1);
                        if (!var9) {
                           String var10 = var2.group(3);
                           if (var10 == null) {
                              var14 = false;
                              break label45;
                           }
                        }
                     }
                  }

                  var14 = true;
               }

               if (var14) {
                  try {
                     String var18 = var2.group(2);
                     String var19 = var18.replace(",", "");
                     BigDecimal var4 = new BigDecimal(var19);
                     String var15 = var2.group(3);
                     BigDecimal var16 = suffixMultiplier(var15);
                     BigDecimal var20 = var4.multiply(var16);
                     var5 = new DonutBalance(var20);
                     if (var3 != null) {
                        BigDecimal var11 = var5.amount;
                        BigDecimal var17 = var3.amount;
                        int var12 = var11.compareTo(var17);
                        if (var12 > 0) {
                           break;
                        }
                        continue;
                     }
                     break;
                  } catch (RuntimeException var22) {
                  }
               }
            }

            try {
               var3 = var5;
               var3 = var5;
            } catch (RuntimeException var21) {
            }
         }
      } else {
         return Optional.empty();
      }
   }

   public String toRawAmount() {
      return this.amount.toBigIntegerExact().toString();
   }

   public String formatCompact() {
      BigDecimal[] var2 = new BigDecimal[4];
      BigDecimal var1 = new BigDecimal("1000000000000");
      var2[0] = var1;
      BigDecimal var10 = new BigDecimal("1000000000");
      var2[1] = var10;
      BigDecimal var11 = new BigDecimal("1000000");
      var2[2] = var11;
      BigDecimal var12 = new BigDecimal("1000");
      var2[3] = var12;
      String[] var3 = new String[]{"T", "B", "M", "K"};

      for (int var4 = 0; var4 < var2.length; var4++) {
         BigDecimal var5 = this.amount;
         BigDecimal var7 = var2[var4];
         int var6 = var5.compareTo(var7);
         if (var6 >= 0) {
            BigDecimal var8 = var2[var4];
            String var9 = var3[var4];
            return "$" + this.amount.divide(var8, 2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + var9;
         }
      }

      return "$" + this.toRawAmount();
   }

   private static BigDecimal suffixMultiplier(String var0) {
      if (var0 != null && !var0.isBlank()) {
         return switch (var0.toUpperCase(Locale.ROOT)) {
            case "K" -> new BigDecimal("1000");
            case "M" -> new BigDecimal("1000000");
            case "B" -> new BigDecimal("1000000000");
            case "T" -> new BigDecimal("1000000000000");
            default -> BigDecimal.ONE;
         };
      } else {
         return BigDecimal.ONE;
      }
   }

   private static boolean containsBalanceLabel(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      boolean var2;
      if (!var1.contains("money") && !var1.contains("balance") && !var1.contains("wallet") && !var1.contains("cash")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean containsCustomFontGlyph(String var0) {
      return var0.codePoints().anyMatch(var0x -> {
         boolean var1;
         if (var0x >= 57344 && var0x <= 63743) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      });
   }

   static {
      BigDecimal var0 = new BigDecimal("1000000000000000000000000000000");
      MAX_BALANCE = var0;
   }
}
