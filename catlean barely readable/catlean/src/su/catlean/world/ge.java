package su.catlean.world;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

final class ge {
   @NotNull
   private final Entity S;
   private final float v;
   private final double D;
   private final double p;
   private final double h;
   private int N;
   private static final long a = xf.a(6397204815464971533L, -8502255358576812639L, MethodHandles.lookup().lookupClass()).a(191826568513382L);
   private static final String b;
   private static final long c;

   public ge(@NotNull Entity var1, float var2, double var3, long var5, double var7, double var9, int var11) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, b);
      super();
      this.S = var1;
      int k = xm.a<"m">(-6444202386478489307L, var5);
      this.v = var2;
      int i = k;
      this.D = var3;
      this.p = var7;
      this.h = var9;
      this.N = var11;
      if (i != 0) {
         int j = xm.a<"m">(-6464010100962553776L, var5);
         xm.a<"m">(++j, -6431299593928626261L, var5);
      }
   }

   public ge(Entity var1, float var2, long var3, double var5, double var7, double var9, int var11, int var12, DefaultConstructorMarker var13) {
      var3 = a ^ var3;
      long i = var3 ^ 89485955386705L;
      if ((var12 & (int)c) != 0) {
         var11 = 0;
      }

      this(var1, var2, var5, i, var7, var9, var11);
   }

   @NotNull
   public final Entity s() {
      return this.S;
   }

   public final float O() {
      return this.v;
   }

   public final double g() {
      return this.D;
   }

   public final double M() {
      return this.p;
   }

   public final double p() {
      return this.h;
   }

   public final int V() {
      return this.N;
   }

   public final void L(int var1) {
      this.N = var1;
   }

   public final float G(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 59531525951323L;
      int j = xm.a<"m">(-3477157350551861238L, var1);

      try {
         float f = sf.q.e(RangesKt.coerceAtLeast(this.N - 1.0F, 0.0F), i, this.N);
         if (xm.a<"m">(-3502667107372795521L, var1) == 0) {
            xm.a<"m">(++j, -3470460803913220754L, var1);
         }

         return f;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3472943158206707373L, var1);
      }
   }

   static {
      long k = a ^ 69543593242950L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      byte[] abyte1 = cipher1.doFinal("W\u00e7\u00a3|\u0010@\u00af\u00c3".getBytes("ISO-8859-1"));
      String s = a(abyte1).intern();
      byte b0 = -1;
      b = s;
      Cipher cipher;
      cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte2[i] = (byte)(k << i * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long j = 4937620243149460920L;
      byte[] abyte = cipher.doFinal(
         new byte[]{(byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j}
      );
      long i1 = (abyte[0] & 255L) << 56
         | (abyte[1] & 255L) << 48
         | (abyte[2] & 255L) << 40
         | (abyte[3] & 255L) << 32
         | (abyte[4] & 255L) << 24
         | (abyte[5] & 255L) << 16
         | (abyte[6] & 255L) << 8
         | abyte[7] & 255L;
      b0 = -1;
      c = i1;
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
