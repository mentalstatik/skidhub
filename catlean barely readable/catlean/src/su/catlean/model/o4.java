package su.catlean.model;

import java.lang.invoke.MethodHandles;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class o4 {
   @NotNull
   public static final o4 N = new o4();
   private static final long a = xf.a(-259218670190065454L, -2734202257275183334L, MethodHandles.lookup().lookupClass()).a(232049245992145L);

   private o4() {
   }

   public final float r(long param1, float param3, float param4, float param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o4.txt]
   }

   public final double V(@NotNull Number var1) {
      Intrinsics.checkNotNullParameter(var1, "a");
      return Math.sqrt(1.0 - (var1.doubleValue() - 1.0) * (var1.doubleValue() - 1.0));
   }

   public final double a(@NotNull Number var1) {
      Intrinsics.checkNotNullParameter(var1, "x");
      return 1.0 - (0.5 * Math.sin(Math.PI * var1.doubleValue() + (Math.PI / 2)) + 0.5);
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
