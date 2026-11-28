package su.catlean.model;

import java.awt.Color;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class nm {
   private final float K;
   private final float D;
   private final float t;
   private int z;
   @NotNull
   private final Color c;
   private static final long a = xf.a(1208823357694982446L, 3063146503968010373L, MethodHandles.lookup().lookupClass()).a(96372445434400L);
   private static final String b;

   public nm(float var1, char var2, float var3, float var4, int var5, int var6, char var7, @NotNull Color var8) {
      long i = ((long)var2 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48) ^ a;
      xm.a<"m">(7876797760572603268L, i);
      Intrinsics.checkNotNullParameter(var8, b);
      super();

      try {
         this.K = var1;
         this.D = var3;
         this.t = var4;
         this.z = var5;
         this.c = var8;
         if (xm.a<"m">(7876742536127386117L, i) != 0) {
            xm.a<"m">(new int[5], 7921934402220485620L, i);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7903865146063921282L, i);
      }
   }

   public final float A() {
      return this.K;
   }

   public final float M() {
      return this.D;
   }

   public final float j() {
      return this.t;
   }

   public final int t() {
      return this.z;
   }

   public final void k(int var1) {
      this.z = var1;
   }

   @NotNull
   public final Color y() {
      return this.c;
   }

   static {
      long i = a ^ 22138795031327L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u00a5\u0094t\u00cc\u0012T\u0014>".getBytes("ISO-8859-1"));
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
