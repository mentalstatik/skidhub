package su.catlean.model;

import java.io.File;
import java.lang.invoke.MethodHandles;

public final class zw implements Runnable {
   final int o;
   private static final long a = xf.a(-535391774116480546L, -4158205117583157342L, MethodHandles.lookup().lookupClass()).a(166735770820293L);

   public zw(int var1) {
      this.o = var1;
   }

   @Override
   public final void run() {
      long i = a ^ 38379698296355L;
      long j = i ^ 41714070293450L;
      long i3 = i ^ 20623988682372L;
      int k = (int)((i ^ 20623988682372L) >>> 32);
      int l = (int)((i ^ 20623988682372L) << 32 >>> 48);
      int i1 = (int)(i3 << 48 >>> 48);
      i3 = i ^ 20623988682372L;
      int j1 = (int)((i ^ 20623988682372L) >>> 32);
      int k1 = (int)((i ^ 20623988682372L) << 32 >>> 48);
      int l1 = (int)(i3 << 48 >>> 48);
      Thread.sleep(this.o);
      boolean flag = false;
      int l2 = xm.a<"m">(4923009968379662324L, i);
      un.W.j(j);
      File[] afile = y7.C();
      int i2 = l2;
      boolean flag1 = false;
      int j2 = 0;
      int k2 = afile.length;

      while (true) {
         if (j2 < k2) {
            File file1 = afile[j2];
            File file2 = file1;
            boolean flag2 = false;

            try {
               file2.mkdirs();
               j2++;
               if (i2 != 0) {
                  break;
               }

               if (i2 == 0) {
                  continue;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5019843704965394335L, i);
            }
         }

         un.W.Q().b(j1, (char)k1, (short)l1);
         un.W.R().b(k, (char)l, (short)i1);
         ny.T.E();
         break;
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
