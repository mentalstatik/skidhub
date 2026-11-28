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

public final class dw implements VertexConsumer {
   @NotNull
   private final wg F;
   @NotNull
   private final Color j;
   @NotNull
   private final float[] W;
   @NotNull
   private final float[] D;
   @NotNull
   private final float[] e;
   @NotNull
   private final float[] o;
   @NotNull
   private final float[] m;
   private int O;
   private static final long a = xf.a(-371561244658633215L, 1457010087627394341L, MethodHandles.lookup().lookupClass()).a(4414869637520L);
   private static final String b;

   public dw(@NotNull wg var1, int var2, int var3, @NotNull Color var4, byte var5) {
      long i = ((long)var2 << 32 | (long)var3 << 40 >>> 32 | (long)var5 << 56 >>> 56) ^ a;
      Intrinsics.checkNotNullParameter(var1, b);
      Intrinsics.checkNotNullParameter(var4, "c");
      super();
      this.F = var1;
      this.j = var4;
      this.W = new float[4];
      this.D = new float[4];
      this.e = new float[4];
      this.o = new float[4];
      this.m = new float[4];
   }

   @NotNull
   public final wg y() {
      return this.F;
   }

   @NotNull
   public final Color g() {
      return this.j;
   }

   @NotNull
   public VertexConsumer addVertex(float var1, float var2, float var3) {
      this.W[this.O] = var1;
      this.D[this.O] = var2;
      this.e[this.O] = var3;
      return this;
   }

   @NotNull
   public dw i(int var1, int var2, int var3, int var4) {
      return this;
   }

   @NotNull
   public dw o(int var1) {
      return this;
   }

   @NotNull
   public VertexConsumer setUv(float param1, float param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dw.txt]
   }

   @NotNull
   public dw Q(int var1, int var2) {
      return this;
   }

   @NotNull
   public dw s(int var1, int var2) {
      return this;
   }

   @NotNull
   public dw g(float var1, float var2, float var3) {
      return this;
   }

   @NotNull
   public dw E(float var1) {
      return this;
   }

   public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
      return this.i(var1, var2, var3, var4);
   }

   public VertexConsumer setColor(int var1) {
      return this.o(var1);
   }

   public VertexConsumer setUv1(int var1, int var2) {
      return this.Q(var1, var2);
   }

   public VertexConsumer setUv2(int var1, int var2) {
      return this.s(var1, var2);
   }

   public VertexConsumer setNormal(float var1, float var2, float var3) {
      return this.g(var1, var2, var3);
   }

   public VertexConsumer setLineWidth(float var1) {
      return this.E(var1);
   }

   static {
      long i = a ^ 129465706504667L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int jx = 1; jx < 8; jx++) {
         abyte1[jx] = (byte)(i << jx * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u008aMj\u00be\u00a4E\u00e3\u00b0".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
