package dev.nova.client.session;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;

public final class DisabledPaymentTransfer {

   private DisabledPaymentTransfer() {}

   public static void A() {
   }

   public static void B() {
   }

   public static void A(String var0, DisabledBalanceMonitor var1) {
   }

   public static void A(DisabledBalanceMonitor var0) {
   }

   public static void A(MinecraftClient var0) {
   }

   static final class PendingTransfer {
      private final String component1;
      private final String component2;
      private final String component3;
      private final String component4;
      private final boolean component5;
      private final boolean component6;

      PendingTransfer(String component1, String component2, String component3, String component4, boolean component5, boolean component6) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
         this.component5 = component5;
         this.component6 = component6;
      }

      public String component1() { return this.component1; }

      public String component2() { return this.component2; }

      public String component3() { return this.component3; }

      public String component4() { return this.component4; }

      public boolean component5() { return this.component5; }

      public boolean component6() { return this.component6; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != PendingTransfer.class) return false;
         PendingTransfer other = (PendingTransfer) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3)
            && java.util.Objects.equals(this.component4, other.component4)
            && this.component5 == other.component5
            && this.component6 == other.component6;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         hash = 31 * hash + java.util.Objects.hashCode(this.component4);
         hash = 31 * hash + Boolean.hashCode(this.component5);
         hash = 31 * hash + Boolean.hashCode(this.component6);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("PendingTransfer[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         text.append(", component5=").append((Object) this.component5);
         text.append(", component6=").append((Object) this.component6);
         return text.append(']').toString();
      }

      public PendingTransfer(String var1, String var2, String var3, String var4, boolean var5) {
         this(var1, var2, var3, var4, false, var5);
      }

      public DisabledPaymentTransfer.PendingTransfer A() {
         return new DisabledPaymentTransfer.PendingTransfer(this.component1, this.component2, this.component3, this.component4, true, this.component6);
      }

      public DisabledPaymentTransfer.PendingTransfer D() {
         return new DisabledPaymentTransfer.PendingTransfer(this.component1, this.component2, this.component3, this.component4, true, true);
      }
   }
}
