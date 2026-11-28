package su.catlean.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class zk implements DynamicUniform {
   @NotNull
   private final Vec2 T;
   @NotNull
   private final Vec2 H;
   @NotNull
   private final Color u;
   private final float r;
   private final float A;
   private final float t;
   private static final long a = xf.a(1928584647485050723L, 3289104544390636008L, MethodHandles.lookup().lookupClass()).a(144101592650823L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public zk(long var1, @NotNull Vec2 var3, @NotNull Vec2 var4, @NotNull Color var5, float var6, float var7, float var8) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"t">(22925, 8637764662264699581L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"t">(17731, 6740420817833133690L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"t">(1521, 2550252738199373514L ^ var1));
      super();
      this.T = var3;
      this.H = var4;
      this.u = var5;
      this.r = var6;
      this.A = var7;
      this.t = var8;
   }

   @NotNull
   public final Vec2 D() {
      return this.T;
   }

   @NotNull
   public final Vec2 o() {
      return this.H;
   }

   @NotNull
   public final Color K() {
      return this.u;
   }

   public final float m() {
      return this.r;
   }

   public final float n() {
      return this.A;
   }

   public final float F() {
      return this.t;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 139761285444973L;
      long j = i ^ 32565596020917L;
      long k = i ^ 80903150240751L;
      long l1 = i ^ 54797987531853L;
      int l = (int)((i ^ 54797987531853L) >>> 48);
      int i1 = (int)((i ^ 54797987531853L) << 16 >>> 48);
      int j1 = (int)(l1 << 32 >>> 32);
      long k1 = i ^ 140190658862543L;
      Intrinsics.checkNotNullParameter(var1, a<"t">(1987, 7139421508819736217L ^ i));
      Std140Builder.intoBuffer(var1)
         .putVec2(this.T.x, this.T.y)
         .putVec4(sf.q.o(k1, this.u), sf.q.z(this.u, k), sf.q.Y((short)l, (short)i1, j1, this.u), sf.q.g(j, this.u))
         .putFloat(this.r)
         .putVec2(this.H.x, this.H.y)
         .putFloat(this.A)
         .putFloat(this.t);
   }

   @NotNull
   public final Vec2 t() {
      return this.T;
   }

   @NotNull
   public final Vec2 h() {
      return this.H;
   }

   @NotNull
   public final Color G() {
      return this.u;
   }

   public final float L() {
      return this.r;
   }

   public final float Z() {
      return this.A;
   }

   public final float I() {
      return this.t;
   }

   @NotNull
   public final zk V(@NotNull Vec2 var1, @NotNull Vec2 var2, @NotNull Color var3, float var4, float var5, long var6, float var8) {
      var6 = a ^ var6;
      long i = var6 ^ 46742289104144L;
      Intrinsics.checkNotNullParameter(var1, a<"t">(10504, 292827488470259332L ^ var6));
      Intrinsics.checkNotNullParameter(var2, a<"t">(11023, 8908062385592620172L ^ var6));
      Intrinsics.checkNotNullParameter(var3, a<"t">(8846, 5153012180128292108L ^ var6));
      return new zk(i, var1, var2, var3, var4, var5, var8);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/zk.txt]
   public static zk g(long var0, zk var2, Vec2 var3, Vec2 var4, Color var5, float var6, float var7, float var8, int var9, Object var10) {
      var0 = a ^ var0;
      long i = var0 ^ 12990329034282L;
      int[] aint = xm.a<"m">(-8342591730563989836L, var0);

      int j;
      label113: {
         label112: {
            try {
               j = var9 & 1;
               if (aint == null) {
                  break label113;
               }

               if (j == 0) {
                  break label112;
               }
            } catch (NumberFormatException numberformatexception7) {
               throw xm.a<"m">(numberformatexception7, -8287149294120109289L, var0);
            }

            var3 = var2.T;
         }

         j = var9 & 2;
      }

      int[] aint1;
      label104: {
         label103: {
            label102: {
               try {
                  aint1 = aint;
                  if (var0 < 0L) {
                     break label104;
                  }

                  if (aint == null) {
                     break label103;
                  }

                  if (j == 0) {
                     break label102;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, -8287149294120109289L, var0);
               }

               var4 = var2.H;
            }

            j = var9 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -8287149294120109289L, var0);
         }
      }

      label91: {
         label90: {
            label89: {
               try {
                  if (var0 < 0L) {
                     break label91;
                  }

                  if (aint1 == null) {
                     break label90;
                  }

                  if (j == 0) {
                     break label89;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, -8287149294120109289L, var0);
               }

               var5 = var2.u;
            }

            j = var9 & b<"m">(13048, 7596925589397430149L ^ var0);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -8287149294120109289L, var0);
         }
      }

      label78: {
         label77: {
            label76: {
               try {
                  if (var0 < 0L) {
                     break label78;
                  }

                  if (aint1 == null) {
                     break label77;
                  }

                  if (j == 0) {
                     break label76;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, -8287149294120109289L, var0);
               }

               var6 = var2.r;
            }

            j = var9 & b<"m">(19964, 5744859394325782660L ^ var0);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -8287149294120109289L, var0);
         }
      }

      label65: {
         label64: {
            try {
               if (aint1 == null) {
                  break label65;
               }

               if (j == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -8287149294120109289L, var0);
            }

            var7 = var2.A;
         }

         j = var9 & b<"m">(32236, 2014921929104691346L ^ var0);
      }

      if (j != 0) {
         var8 = var2.t;
      }

      return var2.V(var3, var4, var5, var6, var7, i, var8);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 48800439749683L;
      float fx = this.t;
      float f1 = this.A;
      float f2 = this.r;
      Color color = this.u;
      Vec2 vec2 = this.H;
      Vec2 vec21 = this.T;
      return a<"t">(12787, 6174528846537071100L ^ i)
         + vec21
         + a<"t">(17915, 3565112756312337915L ^ i)
         + vec2
         + a<"t">(30855, 6150989638368972929L ^ i)
         + color
         + a<"t">(26107, 209452454204526076L ^ i)
         + f2
         + a<"t">(7598, 6686403155897300384L ^ i)
         + f1
         + a<"t">(29311, 7185786888662768250L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 119174680501990L;
      int j = this.T.hashCode();
      j = j * b<"m">(22162, 244425994077399352L ^ i) + this.H.hashCode();
      j = j * b<"m">(12057, 3859168442760695984L ^ i) + this.u.hashCode();
      j = j * b<"m">(12057, 3859168442760695984L ^ i) + Float.hashCode(this.r);
      j = j * b<"m">(12057, 3859168442760695984L ^ i) + Float.hashCode(this.A);
      return j * b<"m">(12057, 3859168442760695984L ^ i) + Float.hashCode(this.t);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zk.txt]
   }

   static {
      long i1 = a ^ 98681926693519L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/zk/1.txt>";
      int l1 = 1393 /* encrypted table #0, raw/blobs/zk/0.txt */;
      char c0 = ' ';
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[13];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "Y0\u0017\u00d4\u00fe\u0010\\-\u00f9\u00b4@A\u008e\u00d2\u001dr\u0094\u00ca\u009f\u00e6\u00cdV\u00e1\u0085";
                     int k = "Y0\u0017\u00d4\u00fe\u0010\\-\u00f9\u00b4@A\u008e\u00d2\u001dr\u0094\u00ca\u009f\u00e6\u00cdV\u00e1\u0085".length();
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

                                 s = "\u00f9\u00e3Au\u00005\u00c3\u00ee\u009f\u008eb'\u0012\u00b3!\u00a4";
                                 k = "\u00f9\u00e3Au\u00005\u00c3\u00ee\u009f\u008eb'\u0012\u00b3!\u00a4".length();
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
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00f08\u00c6w}T\u00aa\u00fc\u0080\u0092\u0000\u00f9+\u00ee\u00e9/v:l\u000f\u00f4\u00e8\u00cc1 \u0080\u00fd\u00e8\u001a}\u00e2\u0019\u00b1\u0017\u00e0\u00bd\u009bn\u00d42\u00b6f\u008c\u00baw\u00a8\u00b0\u007f\u00b0\u00079\u0013)\u00e2\u00d1\u00db\u008e";
                  l1 = "\u00f08\u00c6w}T\u00aa\u00fc\u0080\u0092\u0000\u00f9+\u00ee\u00e9/v:l\u000f\u00f4\u00e8\u00cc1 \u0080\u00fd\u00e8\u001a}\u00e2\u0019\u00b1\u0017\u00e0\u00bd\u009bn\u00d42\u00b6f\u008c\u00baw\u00a8\u00b0\u007f\u00b0\u00079\u0013)\u00e2\u00d1\u00db\u008e"
                     .length();
                  c0 = 24;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 26001;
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
            throw new RuntimeException("su/catlean/zk", exception);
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
         throw new RuntimeException("su/catlean/zk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 24811;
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
            throw new RuntimeException("su/catlean/zk", exception);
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
         throw new RuntimeException("su/catlean/zk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
