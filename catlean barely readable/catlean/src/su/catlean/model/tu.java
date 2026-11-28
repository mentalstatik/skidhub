package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;

public final class tu {
   private final float i;
   private final float v;
   private final float Z;
   private final float V;
   private final float m;
   private final float C;
   private final int J;
   private final int z;
   private final int G;
   private final int O;
   private final int g;
   private final int o;
   private final float Q;
   @NotNull
   private final Matrix3x2f P;
   @Nullable
   private final v8 w;
   private static final long a = xf.a(4256507480287429430L, 709132156457097981L, MethodHandles.lookup().lookupClass()).a(35307287894288L);
   private static final String b;
   private static final long c;

   public tu(
      float var1,
      long var2,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      float var15,
      @NotNull Matrix3x2f var16,
      @Nullable v8 var17
   ) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var16, b);
      super();
      this.i = var1;
      this.v = var4;
      this.Z = var5;
      this.V = var6;
      this.m = var7;
      this.C = var8;
      this.J = var9;
      this.z = var10;
      this.G = var11;
      this.O = var12;
      this.g = var13;
      this.o = var14;
      this.Q = var15;
      this.P = var16;
      this.w = var17;
   }

   public tu(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      long var13,
      float var15,
      Matrix3x2f var16,
      v8 var17,
      int var18,
      DefaultConstructorMarker var19
   ) {
      var13 = a ^ var13;
      long ix = var13 ^ 74067449030104L;
      if ((var18 & (int)c) != 0) {
         var17 = ha.l.w();
      }

      this(var1, ix, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var15, var16, var17);
   }

   public final float S() {
      return this.i;
   }

   public final float t() {
      return this.v;
   }

   public final float U() {
      return this.Z;
   }

   public final float l() {
      return this.V;
   }

   public final float E() {
      return this.m;
   }

   public final float I() {
      return this.C;
   }

   public final int d() {
      return this.J;
   }

   public final int L() {
      return this.z;
   }

   public final int D() {
      return this.G;
   }

   public final int m() {
      return this.O;
   }

   public final int Q() {
      return this.g;
   }

   public final int P() {
      return this.o;
   }

   public final float n() {
      return this.Q;
   }

   @NotNull
   public final Matrix3x2f r() {
      return this.P;
   }

   @Nullable
   public final v8 J() {
      return this.w;
   }

   static {
      long k = a ^ 47221527777889L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      byte[] abyte1 = cipher1.doFinal("k\u00b0-F\u00dc\u008c\u00f1=".getBytes("ISO-8859-1"));
      String s = a(abyte1).intern();
      byte b0 = -1;
      b = s;
      Cipher cipher;
      cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int ix = 1; ix < 8; ix++) {
         abyte2[ix] = (byte)(k << ix * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long j = 8307143587100769324L;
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
