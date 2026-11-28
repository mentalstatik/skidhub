package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class gq {
   @NotNull
   private final String I;
   @Nullable
   private Object w;
   private static String[] J;
   private static final long a = xf.a(6524479150305695980L, -3812555019551639238L, MethodHandles.lookup().lookupClass()).a(86771546344332L);
   private static final String b;

   public gq(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b);
      String[] astring1 = xm.a<"m">(2281369637305186519L, var1);
      super();
      String[] astring = astring1;
      this.I = var3;
      if (astring != null) {
         int i = xm.a<"m">(2275485267581184399L, var1);
         xm.a<"m">(++i, 2260934405455189620L, var1);
      }
   }

   @NotNull
   public final String x() {
      return this.I;
   }

   @Nullable
   public final Object b() {
      return this.w;
   }

   public final void u(@Nullable Object var1) {
      this.w = var1;
   }

   public static void c(String[] var0) {
      J = var0;
   }

   public static String[] f() {
      return J;
   }

   static {
      long j = a ^ 55496581753166L;
      if (xm.a<"m">(5225316800107753466L, j) != null) {
         xm.a<"m">(new String[2], 5298450688062341806L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal(">\t\u00f9*\u008e\u008c)G".getBytes("ISO-8859-1"));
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
