package su.catlean.model;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class _5 {
   @NotNull
   private final List m;
   private static final long a = xf.a(-3458034557186894690L, -3999196769692175868L, MethodHandles.lookup().lookupClass()).a(1050339577357L);
   private static final String b;

   public _5(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b);
      super();
      this.m = var3;
   }

   @Nullable
   public final String b(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Module[] a_71 = xm.a<"m">(-2253541513966072417L, var1);
      Intrinsics.checkNotNullParameter(var3, "s");
      Iterable iterable = this.m;
      boolean flag = false;
      Iterator iterator = iterable.iterator();
      Module[] a_7 = a_71;

      label27:
      while (iterator.hasNext()) {
         a_71 = (Module[])iterator.next();

         label25:
         while (true) {
            Object object = a_71;
            a_71 = (Module[])object;

            do {
               String s = (String)a_71;
               boolean flag1 = false;
               if (!StringsKt.startsWith$default(s, var3, false, 2, null)) {
                  continue label27;
               }

               a_71 = (Module[])object;
               if (var1 <= 0L) {
                  continue label25;
               }
            } while (a_7 == null);

            return (String)object;
         }
      }

      return (String)null;
   }

   static {
      long i = a ^ 103898789177929L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("P\u000b\u00de\u00c2a4\u008c\u00d6d\u0097\u009f\u00ebD\u0086\u00b0,".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }
}
