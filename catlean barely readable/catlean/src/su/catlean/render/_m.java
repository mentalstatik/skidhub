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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import su.catlean.model._o;

public final class _m {
   @NotNull
   private List C = new ArrayList();
   private static String v;
   private static final long a = xf.a(1074769592614200773L, -8122938571576189320L, MethodHandles.lookup().lookupClass()).a(270472469501030L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public _m() {
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/_m.txt]
   public final void y(@NotNull Matrix3x2fStack var1, long var2, @NotNull Color var4, @NotNull Color var5, boolean var6) {
      var2 = a ^ var2;
      long i = var2 ^ 78384814229371L;
      long j = var2 ^ 15307932089640L;
      long k = var2 ^ 105892703215090L;
      long l = var2 ^ 7503892451924L;
      long i1 = var2 ^ 138434877687896L;
      long j1 = var2 ^ 71284534764508L;
      String s1 = xm.a<"m">(3647508676885489036L, var2);
      Intrinsics.checkNotNullParameter(var1, a<"o">(24780, 5997759182422467997L ^ var2));
      String s = s1;
      Intrinsics.checkNotNullParameter(var4, a<"o">(8606, 4449405131909670093L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"o">(31920, 5353261382398081504L ^ var2));
      float fx = 0.0F;

      label71: {
         label70: {
            try {
               flag2 = this.C.isEmpty();
               if (s == null) {
                  break label71;
               }

               if (!flag2) {
                  break label70;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 3631029165470763275L, var2);
            }

            flag2 = false;
            break label71;
         }

         flag2 = true;
      }

      if (flag2) {
         VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
         Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"o">(12669, 8884966760966173739L ^ var2));
         wg wg = new wg(vertexformat, this.C.size(), false, 4, k, null);
         Iterable iterable = this.C;
         boolean flag = false;

         label58:
         for (Object object : iterable) {
            _o _o = (_o)object;
            boolean flag1 = false;
            float f1 = RangesKt.coerceIn(_o.B() / 10000.0F, 0.0F, 1.0F);
            float f2 = RangesKt.coerceIn(_o.T() / 10000.0F, 0.0F, 1.0F);
            float f3 = RangesKt.coerceIn(_o.I(), 0.0F, 1.0F);
            wg.K(l, _o.S(), _o.z() - 1.0F, _o.r() + _o.T() + 2.0F, fx)
               .J(j, f1, f2)
               .q(new Color(0.0F, 0.0F, f3, f3), j1)
               .K(l, _o.S(), _o.z() - 1.0F, _o.r() - 1.0F, fx)
               .J(j, f1, f2)
               .q(new Color(0.0F, 0.0F, f3, f3), j1)
               .K(l, _o.S(), _o.z() + _o.B() + 2.0F, _o.r() - 1.0F, fx)
               .J(j, f1, f2)
               .q(new Color(0.0F, 0.0F, f3, f3), j1)
               .K(l, _o.S(), _o.z() + _o.B() + 2.0F, _o.r() + _o.T() + 2.0F, fx)
               .J(j, f1, f2)
               .q(new Color(0.0F, 0.0F, f3, f3), j1);
            fx += 0.1F;

            try {
               ;
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 3631029165470763275L, var2);
            }

            while (true) {
               try {
                  if (var2 < 0L || s == null) {
                     break label58;
                  }

                  if (s != null) {
                     break;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, 3631029165470763275L, var2);
               }

               if (var2 > 0L) {
                  break label58;
               }
            }
         }

         label42: {
            try {
               if (var6) {
                  renderpipeline1 = l0.f.z();
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 3631029165470763275L, var2);
            }

            renderpipeline1 = l0.f.u();
         }

         RenderPipeline renderpipeline = renderpipeline1;
         Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)var1);
         long k1 = 2825032528674171001L ^ var2;
         GpuBufferSlice gpubufferslice = so.D.J().writeUniform(new q(3.0F, 3.0F, 3.0F, 3.0F, i, 0.75F, var4, var5, 0.0F));
         Map map = MapsKt.mapOf(TuplesKt.to(a<"o">(11563, k1), qa.c.y()));
         wg.P(wg, renderpipeline, null, gpubufferslice, null, matrix3x2f, map, null, b<"m">(24647, 1292129239453653225L ^ var2), null, i1);
         this.C.clear();
      }
   }

   public final void D(@NotNull Matrix3x2fStack var1, float var2, float var3, float var4, float var5, float var6) {
      Intrinsics.checkNotNullParameter(var1, "m");
      Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)var1);
      this.C.add(new _o(matrix3x2f, var2, var3, var4, var5, var6));
   }

   public static void v(long var0, _m var2, Matrix3x2fStack var3, float var4, float var5, float var6, float var7, float var8, int var9, Object var10) {
      var0 = a ^ var0;
      if ((var9 & b<"m">(22043, 2144346848632868924L ^ var0)) != 0) {
         var8 = 1.0F;
      }

      var2.D(var3, var4, var5, var6, var7, var8);
   }

   public static void r(String var0) {
      v = var0;
   }

   public static String K() {
      return v;
   }

   static {
      long l1 = a ^ 30043246183333L;
      xm.a<"m">("IYEhMc", -218835707064237283L, l1);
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
      String s1 = "\u0087b\u00ac\u00f2\u000f\u009a\u008bm\u00efp\fw\u00f3\u00a3[\u00ceE\u00a9\u00ca\u00f8f[(/\u0010I\u0017\u009b\u00d8\u00c1\u00b4\u00cd\u008f\u00ae#Y\u00c2EGk!\u0010\u00e0\u0080B\u008dR\u00a5\u0098J\u00e9\u00f8M\u00aa\u0087j\u009d\u00b1";
      int k1 = "\u0087b\u00ac\u00f2\u000f\u009a\u008bm\u00efp\fw\u00f3\u00a3[\u00ceE\u00a9\u00ca\u00f8f[(/\u0010I\u0017\u009b\u00d8\u00c1\u00b4\u00cd\u008f\u00ae#Y\u00c2EGk!\u0010\u00e0\u0080B\u008dR\u00a5\u0098J\u00e9\u00f8M\u00aa\u0087j\u009d\u00b1"
         .length();
      char c0 = 24;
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
                     long[] along = new long[2];
                     int j = 0;
                     String s = "u\u0096Qw\u00a0\u0018\u0013\u0001\u00f6H\u00f1\u00c3\u0090j\u00ad\u00b4";
                     int k = "u\u0096Qw\u00a0\u0018\u0013\u0001\u00f6H\u00f1\u00c3\u0090j\u00ad\u00b4".length();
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "wU\u0015{\u0007\u00acC\u00b9\u00e0\u00db\u00a6\u00065\u00f0\u00fa\u00e2(\u00cc]#\u008ad\u00a62\u009b\u009e h\u00a2\u00a0TJ\u008dE\u001a\u00c4\u00d6\u0010=\u00a1\u0083-\u0015Y~\u00f1\u00ee\u001d\u0091\u00a3\u00c5\u00b3<L\u00c2\u00b4\u00c8";
                  k1 = "wU\u0015{\u0007\u00acC\u00b9\u00e0\u00db\u00a6\u00065\u00f0\u00fa\u00e2(\u00cc]#\u008ad\u00a62\u009b\u009e h\u00a2\u00a0TJ\u008dE\u001a\u00c4\u00d6\u0010=\u00a1\u0083-\u0015Y~\u00f1\u00ee\u001d\u0091\u00a3\u00c5\u00b3<L\u00c2\u00b4\u00c8"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13829;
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
            throw new RuntimeException("su/catlean/_m", exception);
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
         throw new RuntimeException("su/catlean/_m" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 3065;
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
            throw new RuntimeException("su/catlean/_m", exception);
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
         throw new RuntimeException("su/catlean/_m" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
