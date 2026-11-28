package dev.larp.addon.util;

import java.util.Random;

public final class TridentCharge {
   public static final int FULL_CHARGE_TICKS = 10;
   public static final int FAST_CHARGE_TICKS = 3;
   private int target = -1;
   private int previousTicks = -1;
   private boolean tickPerfect;
   private boolean fastCharge;
   private int cooldownTicks;

   public TridentCharge() {
   }

   public void reset() {
      this.target = -1;
      this.previousTicks = -1;
      this.cooldownTicks = 0;
   }

   public void onReleased(int var1) {
      if (this.target >= 0) {
         int var12;
         if (this.fastCharge) {
            int var14 = 10 - var1;
            var12 = Math.max(0, var14);
         } else {
            var12 = 0;
         }

         this.reset();
         this.cooldownTicks = var12;
      }
   }

   public boolean shouldRelease(int var1, boolean var2, boolean var3, Random var4) {
      if (this.cooldownTicks > 0) {
         return false;
      } else if (var1 < 0) {
         this.reset();
         return false;
      } else {
         label42: {
            boolean var14 = var3 & var2;
            if (this.target >= 0 && this.tickPerfect == var2 && this.fastCharge == var14) {
               int var33 = this.previousTicks;
               if (var1 >= var33) {
                  break label42;
               }
            }

            this.tickPerfect = var2;
            this.fastCharge = var14;
            int var41;
            if (var14) {
               var41 = 3;
            } else {
               int var43;
               if (var2) {
                  var43 = 0;
               } else {
                  int var44 = var4.nextInt(4);
                  var43 = 2 + var44;
               }

               var41 = 10 + var43;
            }

            this.target = var41;
         }

         this.previousTicks = var1;
         int var40 = this.target;
         return var1 >= var40;
      }
   }

   public boolean waitBeforeRearm() {
      if (this.cooldownTicks == 0) {
         return false;
      } else {
         int var8 = this.cooldownTicks - 1;
         this.cooldownTicks = var8;
         return true;
      }
   }

   public static int chargedRemaining(int var0, int var1) {
      int var8 = var0 - 10;
      int var7 = Math.max(0, var8);
      return Math.min(var1, var7);
   }
}
