package su.catlean;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class SubCategory {
   @NotNull
   private final String i;
   private static int[] e;
   private static final long a = xf.a(-4303883678961045464L, -5699187190810267006L, MethodHandles.lookup().lookupClass()).a(230368400375070L);
   private static final String b;

   public SubCategory(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, b);
      super();
      this.i = var1;
   }

   @NotNull
   public final String U() {
      return this.i;
   }

   public static void E(int[] var0) {
      e = var0;
   }

   public static int[] C() {
      return e;
   }

   static {
      long j = a ^ 91181538178810L;
      if (xm.a<"m">(-6955190789984796765L, j) != null) {
         xm.a<"m">(new int[2], -6976166559676725294L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int ix = 1; ix < 8; ix++) {
         abyte1[ix] = (byte)(j << ix * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u00b5X\u009a\fr\u00c7H\u00b5".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }
}
