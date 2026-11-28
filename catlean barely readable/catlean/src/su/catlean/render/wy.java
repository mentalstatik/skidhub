package su.catlean.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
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
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;

public final class wy {
   private static final long a = xf.a(7892094474340213989L, -7461631116300578196L, MethodHandles.lookup().lookupClass()).a(279801211730470L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public static final void P(
      float var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      long var8,
      @NotNull Color var10,
      @NotNull Color var11,
      @Nullable Matrix3x2fStack var12,
      @NotNull Identifier var13
   ) {
      var8 = a ^ var8;
      long i = var8 ^ 484517763691L;
      long j = var8 ^ 133785959504345L;
      long k = (var8 ^ 29632746601730L) >>> 16;
      int l = (int)((var8 ^ 29632746601730L) << 48 >>> 48);
      long i1 = var8 ^ 50544928481506L;
      long j1 = var8 ^ 53122735142216L;
      Intrinsics.checkNotNullParameter(var10, a<"k">(7446, 7032322120741282295L ^ var8));
      Intrinsics.checkNotNullParameter(var11, a<"k">(29631, 642403324023017304L ^ var8));
      Intrinsics.checkNotNullParameter(var13, a<"k">(26453, 6982832053888949175L ^ var8));
      GpuTextureView gputextureview1 = lz.B(i).getTextureManager().getTexture(var13).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, a<"k">(12408, 1836676072320257176L ^ var8));
      GpuTextureView gputextureview = gputextureview1;
      wg wg = wg.e(
         wg.e(
            wg.e(
               wg.e(new wg(null, 0, false, b<"k">(12950, 376622458820128582L ^ var8), i1, null), k, var0 - 1.0F, var1 - 1.0F, 0.0F, 4, null, (short)l),
               k,
               var0 - 1.0F,
               var1 + var3 + 2.0F,
               0.0F,
               4,
               null,
               (short)l
            ),
            k,
            var0 + var2 + 2.0F,
            var1 + var3 + 2.0F,
            0.0F,
            4,
            null,
            (short)l
         ),
         k,
         var0 + var2 + 2.0F,
         var1 - 1.0F,
         0.0F,
         4,
         null,
         (short)l
      );
      RenderPipeline renderpipeline = l0.f.Z();
      Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)var12);
      GpuBufferSlice gpubufferslice = d2.d.j().writeUniform(new ia(var2, var3, var4, j, var7, var5 / 2.0F, var10, var11, var6));
      Map map = MapsKt.mapOf(TuplesKt.to(a<"k">(4270, 4476478014877002829L ^ var8), gputextureview));
      wg.P(wg, renderpipeline, null, gpubufferslice, null, matrix3x2f, map, null, b<"k">(32612, 8132958651214668469L ^ var8), null, j1);
   }

   static {
      long i1 = a ^ 31924721224167L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k1 = 0;
      String s1 = "Cc\u00f3.y1^\u00cc~].\u00ab\u00fcW\n\u00f7)\u00f2\u00ccl~\u009f\u0010\t[\u0094hh3&\u0018\u008d\u0018k\u0013\u0001\u001aw\u00d4\u00d7F\u00a6\u00bf\u00f7f~K\u00ea\u0010\u00acB\u0018*\u00d9{\u00e1\u00b6 \u0080\u00b4pV\u00f6\u00c5\u001c\u000f)q\u00b5CT\u0018\u0005 \u00cb\u00b0\u00fd\u00a7\u00e8\u00a6\u00b5\u00d16\u0097\u008b(\u00dde\u008b\b";
      int l1 = "Cc\u00f3.y1^\u00cc~].\u00ab\u00fcW\n\u00f7)\u00f2\u00ccl~\u009f\u0010\t[\u0094hh3&\u0018\u008d\u0018k\u0013\u0001\u001aw\u00d4\u00d7F\u00a6\u00bf\u00f7f~K\u00ea\u0010\u00acB\u0018*\u00d9{\u00e1\u00b6 \u0080\u00b4pV\u00f6\u00c5\u001c\u000f)q\u00b5CT\u0018\u0005 \u00cb\u00b0\u00fd\u00a7\u00e8\u00a6\u00b5\u00d16\u0097\u008b(\u00dde\u008b\b"
         .length();
      char c0 = ' ';
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u0085\u00a4\u000fGu\u00117/\u00ff\u0093\u001dm\u00db_X\u00f7";
                     int k = "\u0085\u00a4\u000fGu\u00117/\u00ff\u0093\u001dm\u00db_X\u00f7".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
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
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     e = along;
                     f = new Integer[2];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u00b7\u000e\u00d9Q\u00bck\u00eb\u00f2\u00d0\u00170R\u00fe\u00d7\u00b2\rO[m+\u00bc\u00b2 1\u00b2\u0081\u00f8\u00e5\u0016#\u0011n\u00ab\u00bb\u00af\u0011\u00ba\u00b3M\u0006\u00beh3\u0006\u0090~\u00a7_(\u00b4=@\u001e2>\u0087\u0003\\\u0087\u0018\u009d\u00c8\u00f1{\u00b0\u001b\u00e4\u00ff\u000eM\u0088\u0006\u00a7\u0017\u00a4h\u00fe\rBt\u009d\u00b8\u00b3\u00f4\u00c1~\u00a5\u00d5\u00bc";
                  l1 = "\u00b7\u000e\u00d9Q\u00bck\u00eb\u00f2\u00d0\u00170R\u00fe\u00d7\u00b2\rO[m+\u00bc\u00b2 1\u00b2\u0081\u00f8\u00e5\u0016#\u0011n\u00ab\u00bb\u00af\u0011\u00ba\u00b3M\u0006\u00beh3\u0006\u0090~\u00a7_(\u00b4=@\u001e2>\u0087\u0003\\\u0087\u0018\u009d\u00c8\u00f1{\u00b0\u001b\u00e4\u00ff\u000eM\u0088\u0006\u00a7\u0017\u00a4h\u00fe\rBt\u009d\u00b8\u00b3\u00f4\u00c1~\u00a5\u00d5\u00bc"
                     .length();
                  c0 = '0';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12964;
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
            throw new RuntimeException("su/catlean/wy", exception);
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
         throw new RuntimeException("su/catlean/wy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 5014;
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
            throw new RuntimeException("su/catlean/wy", exception);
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
         throw new RuntimeException("su/catlean/wy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
