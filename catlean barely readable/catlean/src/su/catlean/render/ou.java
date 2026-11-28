package su.catlean.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ou implements VertexConsumer {
   @NotNull
   private final wg p;
   @NotNull
   private final c2 T;
   @NotNull
   private final Color k;
   @NotNull
   private final float[] G;
   @NotNull
   private final float[] i;
   @NotNull
   private final float[] y;
   private int n;
   private static final long a = xf.a(-424307669652668749L, 2305990166970964460L, MethodHandles.lookup().lookupClass()).a(93251923592259L);
   private static final String b;

   public ou(@NotNull wg var1, @NotNull c2 var2, @NotNull Color var3, long var4) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var1, b);
      Intrinsics.checkNotNullParameter(var2, "m");
      Intrinsics.checkNotNullParameter(var3, "c");
      super();
      this.p = var1;
      this.T = var2;
      this.k = var3;
      this.G = new float[4];
      this.i = new float[4];
      this.y = new float[4];
   }

   @NotNull
   public final wg K() {
      return this.p;
   }

   @NotNull
   public final c2 q() {
      return this.T;
   }

   @NotNull
   public final Color c() {
      return this.k;
   }

   @NotNull
   public VertexConsumer addVertex(float param1, float param2, float param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ou.txt]
   }

   @NotNull
   public ou V(int var1, int var2, int var3, int var4) {
      return this;
   }

   @NotNull
   public ou U(int var1) {
      return this;
   }

   @NotNull
   public ou o(float var1, float var2) {
      return this;
   }

   @NotNull
   public ou Y(int var1, int var2) {
      return this;
   }

   @NotNull
   public ou k(int var1, int var2) {
      return this;
   }

   @NotNull
   public ou F(float var1, float var2, float var3) {
      return this;
   }

   @NotNull
   public ou M(float var1) {
      return this;
   }

   public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
      return this.V(var1, var2, var3, var4);
   }

   public VertexConsumer setColor(int var1) {
      return this.U(var1);
   }

   public VertexConsumer setUv(float var1, float var2) {
      return this.o(var1, var2);
   }

   public VertexConsumer setUv1(int var1, int var2) {
      return this.Y(var1, var2);
   }

   public VertexConsumer setUv2(int var1, int var2) {
      return this.k(var1, var2);
   }

   public VertexConsumer setNormal(float var1, float var2, float var3) {
      return this.F(var1, var2, var3);
   }

   public VertexConsumer setLineWidth(float var1) {
      return this.M(var1);
   }

   static {
      long ix = a ^ 39364507376965L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(ix >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(ix << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u0081\u00b3\u00e9\u00c2x8/\u008a".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }
}
