package dev.nova.client.session;

import java.math.BigDecimal;

public final class BalanceThreshold {
   private static final DonutBalance ZERO_BALANCE = new DonutBalance(BigDecimal.ZERO);

   private BalanceThreshold() {
   }

   public static DonutBalance orZero(DonutBalance var0) {
      return var0 == null ? ZERO_BALANCE : var0;
   }
}
