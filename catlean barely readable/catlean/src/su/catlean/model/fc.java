package su.catlean.model;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

public final class fc implements Runnable {
   final int v;
   final Module t;
   private static boolean Q;
   private static final long a = xf.a(8721027295708966459L, 503109113907766317L, MethodHandles.lookup().lookupClass()).a(2268804122969L);

   public fc(int var1, _7 var2) {
      this.v = var1;
      this.t = var2;
   }

   @Override
   public final void run() {
      long i = a ^ 7853911646650L;
      long j = i ^ 72702181015866L;
      Thread.sleep(this.v);
      boolean flag6 = xm.a<"m">(-7611539294221978298L, i);
      boolean flag1 = false;
      Iterable iterable = ClickGuiScreen.l();
      boolean flag2 = false;
      boolean flag = flag6;
      Iterator iterator = iterable.iterator();

      label57:
      while (true) {
         flag6 = iterator.hasNext();

         label54:
         while (flag6) {
            Object object = iterator.next();
            ModulePanel ff = (ModulePanel)object;
            boolean flag3 = false;
            Iterable iterable1 = ff.b();
            boolean flag4 = false;
            if (flag) {
               return;
            }

            for (Object object1 : iterable1) {
               SettingRow w3 = (SettingRow)object1;
               boolean flag5 = false;

               label64: {
                  try {
                     if (flag) {
                        break label64;
                     }

                     flag6 = Intrinsics.areEqual(w3.n(), this.t);
                     if (flag) {
                        continue label54;
                     }
                  } catch (NumberFormatException numberformatexception1) {
                     throw xm.a<"m">(numberformatexception1, -7547347015413845811L, i);
                  }

                  try {
                     if (flag6) {
                        w3.p(j);
                     }
                  } catch (NumberFormatException numberformatexception) {
                     throw xm.a<"m">(numberformatexception, -7547347015413845811L, i);
                  }
               }

               if (flag) {
                  break;
               }
            }

            if (!flag) {
               continue label57;
            }

            return;
         }

         return;
      }
   }

   public static void X(boolean var0) {
      Q = var0;
   }

   public static boolean i() {
      return Q;
   }

   public static boolean c() {
      boolean flag = i();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = a ^ 133573248254284L;
      if (xm.a<"m">(3938432000845026736L, i)) {
         xm.a<"m">(true, 3993365187764210824L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
