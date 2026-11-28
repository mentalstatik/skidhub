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
import su.catlean.module.Module;

public final class gf implements VertexConsumer {
   @NotNull
   private final wg T;
   @NotNull
   private final Color J;
   private static final long a = xf.a(-5444927210759561428L, 4645302152546964750L, MethodHandles.lookup().lookupClass()).a(249806628144922L);
   private static final String b;

   public gf(@NotNull wg var1, long var2, @NotNull Color var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, b);
      Intrinsics.checkNotNullParameter(var4, "c");
      super();
      Module[] a_71 = xm.a<"m">(643114546194063354L, var2);
      this.T = var1;
      Module[] a_7 = a_71;
      this.J = var4;
      if (a_7 == null) {
         int i = xm.a<"m">(608873737966239336L, var2);
         xm.a<"m">(++i, 614584564724564371L, var2);
      }
   }

   @NotNull
   public final wg K() {
      return this.T;
   }

   @NotNull
   public final Color q() {
      return this.J;
   }

   @NotNull
   public VertexConsumer addVertex(float var1, float var2, float var3) {
      long i = a ^ 81352420874859L;
      long i1 = i ^ 57035476398182L;
      int j = (int)((i ^ 57035476398182L) >>> 32);
      int k = (int)((i ^ 57035476398182L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      this.T.L(var1, var2, j, k, var3, (char)l);
      return this;
   }

   @NotNull
   public gf i(int var1, int var2, int var3, int var4) {
      return this;
   }

   @NotNull
   public VertexConsumer setColor(int var1) {
      return this;
   }

   @NotNull
   public VertexConsumer setUv(float var1, float var2) {
      long i = a ^ 124274307265201L;
      long j = i ^ 69963189984080L;
      long k = i ^ 125999535867300L;
      xm.a<"m">(-7747372531431373971L, i);
      this.T.J(j, var1, var2).q(this.J, k);

      try {
         VertexConsumer vertexconsumer = this;
         if (xm.a<"m">(-7718000366101978369L, i) == 0) {
            xm.a<"m">(new Module[3], -7780970827473081844L, i);
         }

         return vertexconsumer;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7757594138289334342L, i);
      }
   }

   @NotNull
   public gf q(int var1, int var2) {
      return this;
   }

   @NotNull
   public gf a(int var1, int var2) {
      return this;
   }

   @NotNull
   public gf E(float var1, float var2, float var3) {
      return this;
   }

   @NotNull
   public gf u(float var1) {
      return this;
   }

   public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
      return this.i(var1, var2, var3, var4);
   }

   public VertexConsumer setUv1(int var1, int var2) {
      return this.q(var1, var2);
   }

   public VertexConsumer setUv2(int var1, int var2) {
      return this.a(var1, var2);
   }

   public VertexConsumer setNormal(float var1, float var2, float var3) {
      return this.E(var1, var2, var3);
   }

   public VertexConsumer setLineWidth(float var1) {
      return this.u(var1);
   }

   static {
      long i = a ^ 82070370471731L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("7!|\u00ba\u00d2\u00cb\u0091\u000b".getBytes("ISO-8859-1"));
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
