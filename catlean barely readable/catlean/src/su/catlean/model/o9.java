package su.catlean.model;

import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class o9 {
   @NotNull
   public static final o9 E = new o9();
   @NotNull
   private static final List j = new ArrayList();
   private static boolean x;
   private static int t;
   private static Module[] c;
   private static final long a = xf.a(-263815141124126212L, -1426967320855652049L, MethodHandles.lookup().lookupClass()).a(134067983923502L);

   private o9() {
   }

   @NotNull
   public final List n() {
      return j;
   }

   public final boolean F() {
      return x;
   }

   public final void N(boolean var1) {
      x = var1;
   }

   public final int p() {
      return t;
   }

   public final void Z(int var1) {
      t = var1;
   }

   public final void R(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o9.txt]
   }

   static {
      long i = a ^ 72063880181489L;
      xm.a<"m">(null, -2979027777945026241L, i);
   }

   public static void h(Module[] var0) {
      c = var0;
   }

   public static Module[] Z() {
      return c;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
