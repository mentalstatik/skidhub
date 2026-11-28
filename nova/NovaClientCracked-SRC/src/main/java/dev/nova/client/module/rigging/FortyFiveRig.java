package dev.nova.client.module.rigging;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public final class FortyFiveRig {
   private static final FortyFiveRig B;
   public boolean A;

   private FortyFiveRig() {
   }

   public static FortyFiveRig E() {
      return B;
   }

   public void A(int var1) {
      BlackjackRig var2 = BlackjackRig.R();
      var2.C(true);
      var2.A(this.A);
      if (!this.A) {
         var2.n();
      } else {
         var2.A(var1);
      }
   }

   public void C() {
      if (this.A) {
         BlackjackRig.R().n();
      }
   }

   public int B() {
      int var1;
      if (this.A) {
         var1 = BlackjackRig.R().E();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public String F() {
      String var1;
      if (this.A) {
         var1 = BlackjackRig.R().m();
      } else {
         var1 = "none";
      }

      return var1;
   }

   public int D() {
      return BlackjackRig.R().i();
   }

   public int A() {
      return BlackjackRig.R().o();
   }

   public String G() {
      return BlackjackRig.R().Q();
   }

   public void A(MinecraftClient var1) {
      if (this.A) {
         BlackjackRig var2 = BlackjackRig.R();
         var2.C(true);
         var2.A(true);
         var2.H(var1);
      }
   }

   static {
      FortyFiveRig var0 = new FortyFiveRig();
      B = var0;
   }
}
