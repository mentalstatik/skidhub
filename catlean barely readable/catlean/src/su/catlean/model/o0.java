package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.IPasteable;

public final class o0 {
   private static boolean t;
   private static final long a = xf.a(3301039883076309824L, -675436569661225190L, MethodHandles.lookup().lookupClass()).a(20885355539621L);
   private static final String b;

   public static final void F(@NotNull IPasteable var0, long var1) {
      var1 = a ^ var1;
      boolean flag1 = xm.a<"m">(8404530855682519981L, var1);
      Intrinsics.checkNotNullParameter(var0, b);
      boolean flag = flag1;
      Runtime.getRuntime().addShutdownHook(new k1());
      if (!flag) {
         int i = xm.a<"m">(8426984076406819768L, var1);
         xm.a<"m">(++i, 8429944138400136681L, var1);
      }
   }

   public static void H(boolean var0) {
      t = var0;
   }

   public static boolean h() {
      return t;
   }

   public static boolean p() {
      boolean flag = h();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j = a ^ 111239945380539L;
      if (!xm.a<"m">(-2701727678890402418L, j)) {
         xm.a<"m">(true, -2729138688881976258L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u00f7~\u0084\u00baG\fA\u0016".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
