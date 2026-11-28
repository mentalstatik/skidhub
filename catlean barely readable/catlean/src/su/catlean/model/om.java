package su.catlean.model;

import java.lang.invoke.MethodHandles;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.cf;

public final class om {
   private static int O;

   private om() {
   }

   @NotNull
   public final cf o() {
      return new cf();
   }

   public om(DefaultConstructorMarker var1) {
      this();
   }

   public static void y(int var0) {
      O = var0;
   }

   public static int B() {
      return O;
   }

   public static int C() {
      int i = B();

      try {
         return i == 0 ? 23 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = xf.a(6349263660037175322L, -4404732312035901751L, MethodHandles.lookup().lookupClass()).a(121657566800241L) ^ 70333068296029L;
      if (xm.a<"m">(5400343225525440040L, i) != 0) {
         xm.a<"m">(10, 5335989153766302513L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
