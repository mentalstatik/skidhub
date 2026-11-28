package dev.larp.addon.util;

import java.util.function.LongSupplier;

public final class StepBudget {
   private final LongSupplier clock;
   private long started;
   private int steps;

   public StepBudget() {
      this(System::nanoTime);
   }

   public StepBudget(LongSupplier var1) {
      this.clock = var1;
   }

   public boolean allow() {
      if (this.steps == 8192) {
         return false;
      } else if ((this.steps & 31) == 0 && this.clock.getAsLong() - this.started >= 1000000L) {
         return false;
      } else {
         int var21 = this.steps + 1;
         this.steps = var21;
         return true;
      }
   }

   public void start() {
      long var5 = this.clock.getAsLong();
      this.started = var5;
      this.steps = 0;
   }
}
