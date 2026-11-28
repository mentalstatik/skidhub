package dev.nova.client.module.rigging;

import dev.nova.client.overlay.PaperAndBlackjackOverlay;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public class RussianRouletteRig {
   private static final RussianRouletteRig B;
   public boolean A;

   private RussianRouletteRig() {
   }

   public static RussianRouletteRig D() {
      return B;
   }

   public void A(int var1) {
      BlackjackRig var2 = BlackjackRig.R();
      var2.C(false);
      var2.A(this.A);
      if (!this.A) {
         var2.n();
      } else if (!PaperAndBlackjackOverlay.A(var1)) {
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

   public boolean E() {
      boolean var1;
      if (BlackjackRig.R().E() != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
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

   public String G() {
      String var1;
      if (this.A) {
         var1 = BlackjackRig.R().m();
      } else {
         var1 = "none";
      }

      return var1;
   }

   public int F() {
      return BlackjackRig.R().i();
   }

   public int A() {
      return BlackjackRig.R().o();
   }

   public String H() {
      return BlackjackRig.R().Q();
   }

   public void A(MinecraftClient var1) {
      BlackjackRig var2 = BlackjackRig.R();
      if (!this.A) {
         var2.A(false);
         RigInventoryTracker.B();
         PaperAndBlackjackOverlay.B(this);
      } else {
         var2.C(false);
         var2.A(true);
         var2.H(var1);
         RigInventoryTracker.A(var1);
         PaperAndBlackjackOverlay.B(this);
      }
   }

   static {
      RussianRouletteRig var0 = new RussianRouletteRig();
      B = var0;
   }
}
