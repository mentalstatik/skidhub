package su.catlean.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;

public final class li {
   private static int X;
   private static final long a = xf.a(-5896390656342063369L, 1639934969961735714L, MethodHandles.lookup().lookupClass()).a(90698640402671L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public static final void M(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      @NotNull Color var5,
      @NotNull Color var6,
      @NotNull Color var7,
      @NotNull Color var8,
      @NotNull Matrix3x2fStack var9,
      char var10,
      float var11,
      int var12,
      int var13,
      @NotNull Color var14
   ) {
      long i = ((long)var10 << 48 | (long)var12 << 32 >>> 16 | (long)var13 << 48 >>> 48) ^ a;
      long j = i ^ 98006556922340L;
      long k = (i ^ 74359990728333L) >>> 16;
      int l = (int)((i ^ 74359990728333L) << 48 >>> 48);
      long i1 = i ^ 65810080235659L;
      long j1 = i ^ 128274718092141L;
      long k1 = i ^ 115460402151111L;
      long l1 = i ^ 92566757020995L;
      Intrinsics.checkNotNullParameter(var5, a<"t">(31791, 2010580469145955007L ^ i));
      Intrinsics.checkNotNullParameter(var6, a<"t">(1816, 8364148605423423886L ^ i));
      Intrinsics.checkNotNullParameter(var7, a<"t">(16163, 3724013783138150834L ^ i));
      Intrinsics.checkNotNullParameter(var8, a<"t">(4311, 8823534628864099909L ^ i));
      int j2 = xm.a<"m">(-4311112393173309529L, i);
      Intrinsics.checkNotNullParameter(var9, a<"t">(12341, 7821587547779245742L ^ i));
      Intrinsics.checkNotNullParameter(var14, a<"t">(11389, 7341235723852200682L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"t">(18815, 6065726834107506666L ^ i));
      wg wg = wg.e(
            wg.e(
                  wg.e(
                        wg.e(
                              new wg(vertexformat, 0, false, b<"o">(16480, 6889727304513486778L ^ i), j1, null),
                              k,
                              var0 - 1.0F,
                              var1 - 1.0F,
                              0.0F,
                              4,
                              null,
                              (short)l
                           )
                           .q(var6, l1),
                        k,
                        var0 - 1.0F,
                        var1 + var3 + 2.0F,
                        0.0F,
                        4,
                        null,
                        (short)l
                     )
                     .q(var5, l1),
                  k,
                  var0 + var2 + 2.0F,
                  var1 + var3 + 2.0F,
                  0.0F,
                  4,
                  null,
                  (short)l
               )
               .q(var7, l1),
            k,
            var0 + var2 + 2.0F,
            var1 - 1.0F,
            0.0F,
            4,
            null,
            (short)l
         )
         .q(var8, l1);
      int i2 = j2;
      RenderPipeline renderpipeline = l0.f.N();
      RenderTarget rendertarget1 = lz.B(j).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget1, a<"t">(10967, 2678573661891935300L ^ i));
      RenderTarget rendertarget = rendertarget1;
      Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)var9);
      GpuBufferSlice gpubufferslice = cm.K.Q().writeUniform(new z9(var2, var3, var4, var11 / 2.0F, i1, var14));

      try {
         wg.P(wg, renderpipeline, rendertarget, gpubufferslice, null, matrix3x2f, null, null, b<"o">(10181, 8291621781653854237L ^ i), null, k1);
         if (xm.a<"m">(-4322609946453577192L, i) == 0) {
            xm.a<"m">(++i2, -4309080297467588962L, i);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4251529468004054481L, i);
      }
   }

   public static void m(
      float var0,
      float var1,
      float var2,
      float var3,
      byte var4,
      float var5,
      Color var6,
      Color var7,
      int var8,
      Color var9,
      Color var10,
      int var11,
      Matrix3x2fStack var12,
      float var13,
      Color var14,
      int var15,
      Object var16
   ) {
      long i = ((long)var4 << 56 | (long)var8 << 32 >>> 8 | (long)var11 << 40 >>> 40) ^ a;
      long k1 = i ^ 46448713514976L;
      int j = (int)((i ^ 46448713514976L) >>> 48);
      int k = (int)((i ^ 46448713514976L) << 16 >>> 32);
      int l = (int)(k1 << 48 >>> 48);
      int i1 = xm.a<"m">(-5653619815927663017L, i);

      int j1;
      label25: {
         label24: {
            try {
               j1 = var15 & b<"o">(16785, 8756796312127802275L ^ i);
               if (i1 != 0) {
                  break label25;
               }

               if (j1 == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -5686118642043306042L, i);
            }

            var13 = 0.0F;
         }

         j1 = var15 & b<"o">(2337, 2206450352756638481L ^ i);
      }

      if (j1 != 0) {
         Color color = Color.WHITE;
         Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"t">(4113, 5769595938056106860L ^ i));
         var14 = color;
      }

      M(var0, var1, var2, var3, var5, var6, var7, var9, var10, var12, (char)j, var13, k, l, var14);
   }

   public static void M(int var0) {
      X = var0;
   }

   public static int M() {
      return X;
   }

   public static int S() {
      int i = M();

      try {
         return i == 0 ? 115 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long l1 = a ^ 105298780836631L;
      xm.a<"m">(0, -7449549887725072056L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/li/1.txt>";
      int k1 = 873 /* encrypted table #0, raw/blobs/li/0.txt */;
      char c0 = '(';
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
                     c = new String[9];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "$\u00b9\u00af\u0094\u00aee\u00bdR\u00d6\u00f1*y\u0091\u00f5\u0003+";
                     int k = "$\u00b9\u00af\u0094\u00aee\u00bdR\u00d6\u00f1*y\u0091\u00f5\u0003+".length();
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
                                    f = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "6\u008f\u00bb\u0015\u00039X\u0095 \u00d8\u0000:k!hU";
                                 k = "6\u008f\u00bb\u0015\u00039X\u0095 \u00d8\u0000:k!hU".length();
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

                  s1 = "\u0083K\u00e9\u00df\u00056j\u0087\u00c7\u00ad}\n\u007f<\u00ae\u00c6\u0010`b\u00d4\u0016\u00a3\u000e\u00a2Ij\u0098\\9\u001d\u00f7\u00b1%";
                  k1 = "\u0083K\u00e9\u00df\u00056j\u0087\u00c7\u00ad}\n\u007f<\u00ae\u00c6\u0010`b\u00d4\u0016\u00a3\u000e\u00a2Ij\u0098\\9\u001d\u00f7\u00b1%"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21339;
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
            throw new RuntimeException("su/catlean/li", exception);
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
         throw new RuntimeException("su/catlean/li" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 31250;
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
            throw new RuntimeException("su/catlean/li", exception);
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
         throw new RuntimeException("su/catlean/li" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
