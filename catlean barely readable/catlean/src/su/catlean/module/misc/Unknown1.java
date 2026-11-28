package su.catlean.module.misc;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public final class Unknown1 extends Module {
   @NotNull
   public static final Unknown1 J;
   private static final long a = xf.a(3649647655901198933L, 6963622060941561778L, MethodHandles.lookup().lookupClass()).a(95474337313278L);
   private static final String c;

   private Unknown1(long var1, short var3) {
      long i = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 122852041340311L;
      super(c, SubCategories.K(), null, j, 4, null);
   }

   static {
      long j = a ^ 19489896091437L;
      long k = (j ^ 50926729943354L) >>> 16;
      int l = (int)((j ^ 50926729943354L) << 48 >>> 48);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("g\u00ff\u00c2\u009d.\u007f\u0001)".getBytes("ISO-8859-1"));
      String s = b(abyte).intern();
      byte b0 = -1;
      c = s;
      J = new Unknown1(k, (short)l);
   }

   private static String b(byte[] var0) {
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
