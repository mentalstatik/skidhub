package su.catlean.render;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.Camera;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.gv;

public final class ma {
   @NotNull
   public static final ma G;
   @NotNull
   private static final Identifier S;
   @NotNull
   private static final List M;
   private static final long a = xf.a(1325633989050335117L, -7835843230877772910L, MethodHandles.lookup().lookupClass()).a(143829272479796L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private ma() {
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ma.txt]
   public final void j(@NotNull PoseStack var1, @NotNull AABB var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 132886149949721L;
      long j = var3 ^ 17767730101441L;
      long k3 = var3 ^ 13700482412710L;
      int k = (int)((var3 ^ 13700482412710L) >>> 32);
      int l = (int)((var3 ^ 13700482412710L) << 32 >>> 48);
      int i1 = (int)(k3 << 48 >>> 48);
      long j1 = var3 ^ 86322156078965L;
      long k1 = var3 ^ 47303526243888L;
      long l1 = var3 ^ 98773697039121L;
      long i2 = var3 ^ 116530416821791L;
      long j2 = var3 ^ 62605187085130L;
      long k2 = var3 ^ 93816325460880L;
      long l2 = var3 ^ 80245583562298L;
      long i3 = var3 ^ 137288600424640L;
      long j3 = var3 ^ 129508185877950L;
      boolean flag3 = xm.a<"m">(8938268182998817187L, var3);
      Intrinsics.checkNotNullParameter(var1, "m");
      Intrinsics.checkNotNullParameter(var2, a<"y">(31504, 6826380173481532916L ^ var3));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"y">(8573, 8147045145324029854L ^ var3));
      wg wg = new wg(vertexformat, b<"e">(5337, 4792103030519845875L ^ var3), false, 4, k2, null);
      Color color1 = sf.q.x(i2, zo.p.P(0, i3), 0.1F);
      Color color2 = sf.q.x(i2, zo.p.P(b<"e">(31221, 8041296297571794654L ^ var3), i3), 1.0F);
      boolean flag = flag3;

      try {
         if (!h3.M.Z().isVisible(var2)) {
            return;
         }
      } catch (NumberFormatException numberformatexception2) {
         throw xm.a<"m">(numberformatexception2, 9003702015520547438L, var3);
      }

      Camera camera = lz.B(i).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera);
      Vec3 vec31 = camera.position();
      Intrinsics.checkNotNullExpressionValue(vec31, a<"y">(15199, 8103793216189046206L ^ var3));
      Vec3 vec3 = vec31;
      float fx = (float)(var2.minX - vec3.x());
      float f1 = (float)(var2.minY - vec3.y());
      float f2 = (float)(var2.minZ - vec3.z());
      float f3 = (float)(var2.maxX - vec3.x());
      float f4 = (float)(var2.maxY - vec3.y());
      float f5 = (float)(var2.maxZ - vec3.z());
      float f6 = sf.q.e(lz.l(l1).tickCount - 1.0F, j, lz.l(l1).tickCount) % b<"e">(8241, 3348633654855067417L ^ var3) / 80.0F;
      wg.L(fx, f1, k, l, f2, (char)i1).J(j2, 0.0F + f6, 1.0F).q(color1, j3);
      wg.L(fx, f4, k, l, f2, (char)i1).J(j2, 0.0F + f6, 0.0F).q(color2, j3);
      wg.L(f3, f4, k, l, f2, (char)i1).J(j2, 0.32F + f6, 0.0F).q(color2, j3);
      wg.L(f3, f1, k, l, f2, (char)i1).J(j2, 0.32F + f6, 1.0F).q(color1, j3);
      wg.L(f3, f1, k, l, f2, (char)i1).J(j2, 0.32F + f6, 1.0F).q(color1, j3);
      wg.L(f3, f4, k, l, f2, (char)i1).J(j2, 0.32F + f6, 0.0F).q(color2, j3);
      wg.L(f3, f4, k, l, f5, (char)i1).J(j2, 0.64F + f6, 0.0F).q(color2, j3);
      wg.L(f3, f1, k, l, f5, (char)i1).J(j2, 0.64F + f6, 1.0F).q(color1, j3);
      wg.L(f3, f1, k, l, f5, (char)i1).J(j2, 0.64F + f6, 1.0F).q(color1, j3);
      wg.L(fx, f1, k, l, f5, (char)i1).J(j2, 0.96F + f6, 1.0F).q(color1, j3);
      wg.L(fx, f4, k, l, f5, (char)i1).J(j2, 0.96F + f6, 0.0F).q(color2, j3);
      wg.L(f3, f4, k, l, f5, (char)i1).J(j2, 0.64F + f6, 0.0F).q(color2, j3);
      wg.L(fx, f1, k, l, f5, (char)i1).J(j2, 0.96F + f6, 1.0F).q(color1, j3);
      wg.L(fx, f1, k, l, f2, (char)i1).J(j2, 1.28F + f6, 1.0F).q(color1, j3);
      wg.L(fx, f4, k, l, f2, (char)i1).J(j2, 1.28F + f6, 0.0F).q(color2, j3);
      wg.L(fx, f4, k, l, f5, (char)i1).J(j2, 0.96F + f6, 0.0F).q(color2, j3);
      h3.M.O(var2, Direction.UP, sf.q.x(i2, color2, 0.4F), j1);
      h3.M.i(k1, var2, Direction.UP, sf.q.x(i2, color2, 0.4F));
      wg.P(
         wg,
         l0.f.r(),
         null,
         null,
         var1.last().pose(),
         null,
         MapsKt.mapOf(TuplesKt.to(a<"y">(11861, 1857117379649636528L ^ var3), lz.B(i).getTextureManager().getTexture(S).getTextureView())),
         null,
         b<"e">(22925, 2070982158721719972L ^ var3),
         null,
         l2
      );
      Iterable iterable = M;
      boolean flag1 = false;

      label43:
      for (Object object : iterable) {
         gv gv = (gv)object;
         boolean flag2 = false;
         double d0 = 0.5 + RangesKt.coerceIn(sf.q.e(gv.L() + 1.0F, j, gv.L()) / 8.0F, 0.0F, 0.5F);
         h3 h3 = h3.M;
         AABB aabb1 = var2.setMaxY(var2.maxY - (1.0 - d0)).inflate(-d0, 0.0, -d0);
         Intrinsics.checkNotNullExpressionValue(aabb1, a<"y">(17206, 7312669952435512785L ^ var3));
         Direction direction1 = Direction.UP;
         Color color = sf.q.x(i2, color2, (float)d0);
         Direction direction = direction1;
         AABB aabb = aabb1;

         try {
            h3.i(k1, aabb, direction, color);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 9003702015520547438L, var3);
         }

         do {
            try {
               flag3 = flag;
               if (var3 > 0L) {
                  if (flag) {
                     return;
                  }

                  flag3 = flag;
               }

               if (!flag3) {
                  continue label43;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 9003702015520547438L, var3);
            }
         } while (var3 <= 0L);

         return;
      }
   }

   public final void R(long var1) {
      var1 = a ^ var1;
      int i = (int)((var1 ^ 114573182183711L) >>> 32);
      int j = (int)((var1 ^ 114573182183711L) << 32 >>> 32);
      M.add(new gv(0, 1, null, i, j));
   }

   public final void P() {
      M.removeIf(ma::I);
   }

   private static final boolean W(gv var0) {
      long i = a ^ 136722846990912L;
      boolean flag1 = xm.a<"m">(3829560726686421133L, i);
      Intrinsics.checkNotNullParameter(var0, a<"y">(17343, 8142419201496099955L ^ i));
      int j = var0.L();
      var0.z(j + -1);
      boolean flag = flag1;

      try {
         if (flag) {
            return (boolean)j;
         }

         if (j < 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3881502516985097024L, i);
      }

      return (boolean)0;
   }

   private static final boolean I(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 121607844582735L;
      long l3 = l1 ^ 87594955401381L;
      int i2 = (int)((l1 ^ 87594955401381L) >>> 56);
      int j2 = (int)((l1 ^ 87594955401381L) << 8 >>> 32);
      int k2 = (int)(l3 << 40 >>> 40);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ma/1.txt>";
      int k1 = 803 /* encrypted table #0, raw/blobs/ma/0.txt */;
      char c0 = '8';
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     b = astring;
                     c = new String[8];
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
                     String s = "\u0000\u00c9\u00ed\u00bb\u00f5\u00bf\u00c0\u00bc\u008e\u00ea\u00e66\u0087\u009d\u00d1B";
                     int k = "\u0000\u00c9\u00ed\u00bb\u00f5\u00bf\u00c0\u00bc\u008e\u00ea\u00e66\u0087\u009d\u00d1B".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i3 = j++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i3] = k3;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[4];
                                    G = new ma();
                                    S = q4.f(a<"y">(16770, 2390824549782567237L ^ l1), (byte)i2, j2, k2, a<"y">(10040, 5899549838752669689L ^ l1));
                                    M = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00cd\u001b\u00e7\u00eb;6\u00b7\u0019[T\u009a'\u0085\u00aa%t";
                                 k = "\u00cd\u001b\u00e7\u00eb;6\u00b7\u0019[T\u009a'\u0085\u00aa%t".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           j3 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = " \u00a8l\u00faV\u00c8\u001b\u00ee\u00f0\u001f;\u00da\u00dc\u00df=\u00c4 9\u00af\u0098%\u009b\u008d\u001b\u0016\u0095\u00bf\u00f5K4\u00a6\u0096\u00de\u00e2\u0016\u0082\u0015,[\u00f2\u00cf\u00be\u009c\u00a3\u00aa]\u008f\u0084\u00c0";
                  k1 = " \u00a8l\u00faV\u00c8\u001b\u00ee\u00f0\u001f;\u00da\u00dc\u00df=\u00c4 9\u00af\u0098%\u009b\u008d\u001b\u0016\u0095\u00bf\u00f5K4\u00a6\u0096\u00de\u00e2\u0016\u0082\u0015,[\u00f2\u00cf\u00be\u009c\u00a3\u00aa]\u008f\u0084\u00c0"
                     .length();
                  c0 = 16;
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            b1 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 23509;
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
            throw new RuntimeException("su/catlean/ma", exception);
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
         throw new RuntimeException("su/catlean/ma" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 14879;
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
            throw new RuntimeException("su/catlean/ma", exception);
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
         throw new RuntimeException("su/catlean/ma" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
