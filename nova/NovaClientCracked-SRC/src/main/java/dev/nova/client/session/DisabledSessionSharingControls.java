package dev.nova.client.session;

public final class DisabledSessionSharingControls {
   private static volatile boolean A = true;

   private DisabledSessionSharingControls() {
   }

   public static void C() {
      DisabledBalanceMonitor var0 = DisabledBalanceMonitor.C();
      if (var0 != null && var0.G() != null) {
         var0.G().A(true);
      }

      A = true;
   }

   public static void D() {
      DisabledBalanceMonitor var0 = DisabledBalanceMonitor.C();
      if (var0 != null && var0.G() != null) {
         var0.G().A(false);
      }

      A = true;
   }

   public static boolean F() {
      return A;
   }

   public static String B() {
      String var0;
      if (DisabledBalanceMonitor.C() == null) {
         var0 = "Session reporter is starting.";
      } else {
         var0 = "Core session reporting is configured locally.";
      }

      return var0;
   }

   public static String E() {
      DisabledBalanceMonitor var0 = DisabledBalanceMonitor.C();
      if (var0 == null) {
         return "{}";
      }

      DisabledBalanceMonitor.SessionSnapshot var1 = var0.D();
      String var2 = var1.component1();
      String var3;
      if (var1.component3() == null) {
         var3 = "pending";
      } else {
         var3 = var1.component3().toRawAmount();
      }

      return "{ign:" + var2 + ", balanceRaw:" + var3 + ", clientVersion:" + var1.component6() + ", licenseIdentifier:" + var1.component5() + "}";
   }

   public static String A() {
      return "Not used; Nova reports no installation ID.";
   }
}
