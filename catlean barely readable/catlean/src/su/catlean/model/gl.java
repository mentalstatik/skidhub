package su.catlean.model;

import java.lang.invoke.MethodHandles;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickFactorEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.types.op;

public final class gl implements op {
   @NotNull
   public static final gl D = new gl();
   private static float l = 1.0F;
   private static int H;
   private static final long a = xf.a(8690723476556987659L, 9104381603306152590L, MethodHandles.lookup().lookupClass()).a(137093896156867L);

   private gl() {
   }

   public final float H() {
      return l;
   }

   public final void J(float var1) {
      l = var1;
   }

   public final void l(float var1) {
      l = var1;
   }

   @Flow(
      priority = 20
   )
   private final void b(PlayerUpdateEvent var1) {
      this.l(1.0F);
   }

   @Flow
   private final void a(TickFactorEvent var1) {
      long i = a ^ 54617755758002L;
      boolean flag = xm.a<"m">(5108650981505345662L, i);

      int j;
      label26: {
         label25: {
            try {
               float f;
               j = (f = l - 1.0F) == 0.0F ? 0 : (f < 0.0F ? -1 : 1);
               if (!flag) {
                  break label26;
               }

               if (!j) {
                  break label25;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5115390113008693194L, i);
            }

            j = 0;
            break label26;
         }

         j = 1;
      }

      if (!j) {
         var1.setFactor(l);
         var1.cancel();
      }
   }

   static {
      long i = a ^ 117278221223094L;
      xm.a<"m">(71, 3447164832678946702L, i);
   }

   public static void Q(int var0) {
      H = var0;
   }

   public static int Z() {
      return H;
   }

   public static int t() {
      int i = Z();

      try {
         return i == 0 ? 6 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
