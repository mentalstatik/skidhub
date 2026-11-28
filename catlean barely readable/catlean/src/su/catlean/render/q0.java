package su.catlean.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;

public final class q0 {
   private static int L;
   private static final long a = xf.a(8759612336814065460L, 1310433752733686977L, MethodHandles.lookup().lookupClass()).a(58972797684816L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public static final void y(
      @NotNull Matrix3x2fStack var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      @NotNull Color var9,
      long var10,
      @NotNull Color var12,
      float var13,
      float var14,
      float var15
   ) {
      var10 = a ^ var10;
      long i = (var10 ^ 134884984272960L) >>> 16;
      int j = (int)((var10 ^ 134884984272960L) << 48 >>> 48);
      long k = var10 ^ 39868516933497L;
      long l = var10 ^ 124308443598895L;
      long i1 = var10 ^ 117249011711785L;
      long j1 = var10 ^ 35207682573690L;
      long k1 = var10 ^ 85376874505632L;
      long l1 = var10 ^ 88023929122826L;
      long i2 = var10 ^ 120106410318734L;
      Intrinsics.checkNotNullParameter(var0, a<"u">(11176, 7500045859435034813L ^ var10));
      Intrinsics.checkNotNullParameter(var9, a<"u">(27257, 7826787276639435118L ^ var10));
      int l2 = xm.a<"m">(5397250872874461546L, var10);
      Intrinsics.checkNotNullParameter(var12, a<"u">(15975, 133929008010046833L ^ var10));
      float fx = RangesKt.coerceIn(var3 / 10000.0F, 0.0F, 1.0F);
      int j2 = l2;
      float f1 = RangesKt.coerceIn(var4 / 10000.0F, 0.0F, 1.0F);
      float f2 = RangesKt.coerceIn(var8, 0.0F, 1.0F);
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"u">(6687, 7025522400205768971L ^ var10));
      wg wg = wg.e(
            wg.e(
                  wg.e(
                        wg.e(
                              new wg(vertexformat, 0, false, b<"g">(10891, 6499841291850966676L ^ var10), k1, null),
                              i,
                              var1 - 1.0F,
                              var2 + var4 + 2.0F,
                              0.0F,
                              4,
                              null,
                              (short)j
                           )
                           .J(j1, fx, f1)
                           .q(new Color(0.0F, 0.0F, f2, f2), i2),
                        i,
                        var1 - 1.0F,
                        var2 - 1.0F,
                        0.0F,
                        4,
                        null,
                        (short)j
                     )
                     .J(j1, fx, f1)
                     .q(new Color(0.0F, 0.0F, f2, f2), i2),
                  i,
                  var1 + var3 + 2.0F,
                  var2 - 1.0F,
                  0.0F,
                  4,
                  null,
                  (short)j
               )
               .J(j1, fx, f1)
               .q(new Color(0.0F, 0.0F, f2, f2), i2),
            i,
            var1 + var3 + 2.0F,
            var2 + var4 + 2.0F,
            0.0F,
            4,
            null,
            (short)j
         )
         .J(j1, fx, f1)
         .q(new Color(0.0F, 0.0F, f2, f2), i2);
      RenderPipeline renderpipeline = l0.f.u();
      Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)var0);
      GpuBufferSlice gpubufferslice = so.D
         .J()
         .writeUniform(
            new q(var5, var13, var14, var15, i1, var6 / 2.0F, sf.q.x(l, var9, sf.q.g(k, var9) * sf.q.u()), sf.q.x(l, var12, sf.q.g(k, var12) * sf.q.u()), var7)
         );
      Map map = MapsKt.mapOf(TuplesKt.to(a<"u">(20158, 4163208434933063084L ^ var10), qa.c.y()));
      wg.P(wg, renderpipeline, null, gpubufferslice, null, matrix3x2f, map, null, b<"g">(21481, 1967992968265211895L ^ var10), null, l1);
      if (j2 == 0) {
         int k2 = xm.a<"m">(5390307565443218645L, var10);
         xm.a<"m">(++k2, 5348708713245295406L, var10);
      }
   }

   public static void O(
      Matrix3x2fStack var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      long var8,
      float var10,
      Color var11,
      Color var12,
      float var13,
      float var14,
      float var15,
      byte var16,
      int var17,
      Object var18
   ) {
      long i = (var8 << 8 | (long)var16 << 56 >>> 56) ^ a;
      long j = i ^ 55288410734314L;
      int k = xm.a<"m">(2043544561557117825L, i);

      int l;
      label41: {
         label40: {
            try {
               l = var17 & b<"g">(29001, 8649016700679383968L ^ i);
               if (k != 0) {
                  break label41;
               }

               if (l == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 2025160901929972459L, i);
            }

            var13 = var5;
         }

         l = var17 & b<"g">(7084, 8083388232907686211L ^ i);
      }

      label32: {
         label31: {
            try {
               if (k != 0) {
                  break label32;
               }

               if (l == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 2025160901929972459L, i);
            }

            var14 = var5;
         }

         l = var17 & b<"g">(30499, 4577996844249869773L ^ i);
      }

      if (l != 0) {
         var15 = var5;
      }

      y(var0, var1, var2, var3, var4, var5, var6, var7, var10, var11, j, var12, var13, var14, var15);
   }

   public static void K(int var0) {
      L = var0;
   }

   public static int K() {
      return L;
   }

   public static int R() {
      int i = K();

      try {
         return i == 0 ? 100 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long l1 = a ^ 111414460905561L;
      xm.a<"m">(98, -3334347980314551529L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "\u00de\u00a9e\u0003\u009c\u0093\u0088\u00b8\u00135~\u009f\u0092D\u00d7\u0006v\u0085\u0083\u00f6\u0019]\u00d3\f\u00d5\u00c5P\u00a3T,\u00824\u00d2\u00e5\u007f~\u0096\u00f0h\u00cb\u001a\u00b6\u008c\u00df\u00b3\u00c0~+ \u00e2\u0011\u000fY\t\u00e7\u0003\u0080\u009d&\u00deU\u00b4-%6y\u00c7\u00e7\u0082\u00a1l\u00e7n/[.f\u00ac\u008f\u0002k(>\u00f5\u00ccng\u00b3|\u00bc\u00c3\u00cb\u00a2\u00d4Q\u0005\u00a2\u007f\f\u0011\u00a8\u00b3/\u009b2\u001c\u00ba\u0099\u0005\u00ef\u00de'Pm;\u00e7v\u001e\u00de&\r=";
      int k1 = "\u00de\u00a9e\u0003\u009c\u0093\u0088\u00b8\u00135~\u009f\u0092D\u00d7\u0006v\u0085\u0083\u00f6\u0019]\u00d3\f\u00d5\u00c5P\u00a3T,\u00824\u00d2\u00e5\u007f~\u0096\u00f0h\u00cb\u001a\u00b6\u008c\u00df\u00b3\u00c0~+ \u00e2\u0011\u000fY\t\u00e7\u0003\u0080\u009d&\u00deU\u00b4-%6y\u00c7\u00e7\u0082\u00a1l\u00e7n/[.f\u00ac\u008f\u0002k(>\u00f5\u00ccng\u00b3|\u00bc\u00c3\u00cb\u00a2\u00d4Q\u0005\u00a2\u007f\f\u0011\u00a8\u00b3/\u009b2\u001c\u00ba\u0099\u0005\u00ef\u00de'Pm;\u00e7v\u001e\u00de&\r="
         .length();
      char c0 = '0';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "ky\u00efyB\u00d9\u00cdn\u0097\u00971@\u00c7\u0089\u00aeC\u00f1\u00af\u0006\u00f8*Q\u00d1\u00ac";
                     int k = "ky\u00efyB\u00d9\u00cdn\u0097\u00971@\u00c7\u0089\u00aeC\u00f1\u00af\u0006\u00f8*Q\u00d1\u00ac".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
                              }
                           );
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ee\u0081mt\u0096\u00ab,\u00f4W|\u00c1\u00e3+H\u0089\u0087";
                                 k = "\u00ee\u0081mt\u0096\u00ab,\u00f4W|\u00c1\u00e3+H\u0089\u0087".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "&\u00a7j\u00fd\u00d4&:\u000by\u0004\u00d3\u00e7\u00c1/-\u0094\u0018\u0081\u00a6\u00c8\u0005\u00db\u00cd\u00b7]BN\u00d4\u00bd@A\u00075<\u008e\u00c0\u0000D\u0094\u0088\u0019";
                  k1 = "&\u00a7j\u00fd\u00d4&:\u000by\u0004\u00d3\u00e7\u00c1/-\u0094\u0018\u0081\u00a6\u00c8\u0005\u00db\u00cd\u00b7]BN\u00d4\u00bd@A\u00075<\u008e\u00c0\u0000D\u0094\u0088\u0019"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22547;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/q0", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/q0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 1818;
      if (f[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/q0", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/q0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
