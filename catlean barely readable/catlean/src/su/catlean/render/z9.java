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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class z9 implements DynamicUniform {
   private final float g;
   private final float e;
   private final float s;
   private final float W;
   @NotNull
   private final Color B;
   private static final long a = xf.a(-327287697849695334L, -4378928116969745643L, MethodHandles.lookup().lookupClass()).a(18622795014304L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] h;
   private static final Map i;

   public z9(float var1, float var2, float var3, float var4, long var5, @NotNull Color var7) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var7, a<"r">(1697, 5304540564769830254L ^ var5));
      super();
      this.g = var1;
      this.e = var2;
      this.s = var3;
      this.W = var4;
      this.B = var7;
   }

   public final float R() {
      return this.g;
   }

   public final float b() {
      return this.e;
   }

   public final float L() {
      return this.s;
   }

   public final float E() {
      return this.W;
   }

   @NotNull
   public final Color X() {
      return this.B;
   }

   public void write(@NotNull ByteBuffer var1) {
      long ix = a ^ 136077398834758L;
      long j = ix ^ 17181886880922L;
      long k = ix ^ 100787967754176L;
      long l1 = ix ^ 39481925120098L;
      int l = (int)((ix ^ 39481925120098L) >>> 48);
      int i1 = (int)((ix ^ 39481925120098L) << 16 >>> 48);
      int j1 = (int)(l1 << 32 >>> 32);
      long k1 = ix ^ 120665275884000L;
      Intrinsics.checkNotNullParameter(var1, a<"r">(31491, 3593355667543569354L ^ ix));
      Std140Builder.intoBuffer(var1)
         .putVec2(this.g, this.e)
         .putFloat(this.s)
         .putFloat(this.W)
         .putVec4(sf.q.o(k1, this.B), sf.q.z(this.B, k), sf.q.Y((short)l, (short)i1, j1, this.B), sf.q.g(j, this.B));
   }

   public final float j() {
      return this.g;
   }

   public final float W() {
      return this.e;
   }

   public final float n() {
      return this.s;
   }

   public final float F() {
      return this.W;
   }

   @NotNull
   public final Color l() {
      return this.B;
   }

   @NotNull
   public final z9 c(float var1, float var2, float var3, float var4, @NotNull Color var5, long var6) {
      var6 = a ^ var6;
      long ix = var6 ^ 82544897677674L;
      Intrinsics.checkNotNullParameter(var5, a<"r">(14822, 22503289780446695L ^ var6));
      return new z9(var1, var2, var3, var4, ix, var5);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/z9.txt]
   public static z9 k(long var0, z9 var2, float var3, float var4, float var5, float var6, Color var7, int var8, Object var9) {
      var0 = a ^ var0;
      long ix = var0 ^ 64908808587651L;
      int[] aint = xm.a<"m">(2496125987112325161L, var0);

      int j;
      label89: {
         label88: {
            try {
               j = var8 & 1;
               if (aint == null) {
                  break label89;
               }

               if (j == 0) {
                  break label88;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, 2476555920577629467L, var0);
            }

            var3 = var2.g;
         }

         j = var8 & 2;
      }

      int[] aint1;
      label80: {
         label79: {
            label78: {
               try {
                  aint1 = aint;
                  if (var0 < 0L) {
                     break label80;
                  }

                  if (aint == null) {
                     break label79;
                  }

                  if (j == 0) {
                     break label78;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, 2476555920577629467L, var0);
               }

               var4 = var2.e;
            }

            j = var8 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 2476555920577629467L, var0);
         }
      }

      label67: {
         label66: {
            label65: {
               try {
                  if (var0 <= 0L) {
                     break label67;
                  }

                  if (aint1 == null) {
                     break label66;
                  }

                  if (j == 0) {
                     break label65;
                  }
               } catch (NumberFormatException numberformatexception3) {
                  throw xm.a<"m">(numberformatexception3, 2476555920577629467L, var0);
               }

               var5 = var2.s;
            }

            j = var8 & b<"h">(25786, 5491970385376436105L ^ var0);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 2476555920577629467L, var0);
         }
      }

      label54: {
         label53: {
            try {
               if (aint1 == null) {
                  break label54;
               }

               if (j == 0) {
                  break label53;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, 2476555920577629467L, var0);
            }

            var6 = var2.W;
         }

         j = var8 & b<"h">(30496, 385745567253941266L ^ var0);
      }

      if (j != 0) {
         var7 = var2.B;
      }

      return var2.c(var3, var4, var5, var6, var7, ix);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 65414843643892L;
      Color color = this.B;
      float fx = this.W;
      float f1 = this.s;
      float f2 = this.e;
      float f3 = this.g;
      return a<"r">(12104, 3165281336190283314L ^ ix)
         + f3
         + a<"r">(8388, 458363760053461435L ^ ix)
         + f2
         + a<"r">(1073, 4036129913301960015L ^ ix)
         + f1
         + a<"r">(1723, 5150366010272090050L ^ ix)
         + fx
         + a<"r">(2215, 5474222608805267930L ^ ix)
         + color
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 78260919547920L;
      int j = Float.hashCode(this.g);
      j = j * b<"h">(1381, 2459004312601498607L ^ ix) + Float.hashCode(this.e);
      j = j * b<"h">(2470, 4425147801209773869L ^ ix) + Float.hashCode(this.s);
      j = j * b<"h">(2470, 4425147801209773869L ^ ix) + Float.hashCode(this.W);
      return j * b<"h">(2470, 4425147801209773869L ^ ix) + this.B.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z9.txt]
   }

   static {
      long i1 = a ^ 3230241741073L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/z9/1.txt>";
      int l1 = 686 /* encrypted table #0, raw/blobs/z9/0.txt */;
      char c0 = 24;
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
                     c = new String[8];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String sx = "\u00d75\u00e8\u009c\u00b7\u00fe\u0019\u0007\u001b\u0000!lh>nV";
                     int k = "\u00d75\u00e8\u009c\u00b7\u00fe\u0019\u0007\u001b\u0000!lh>nV".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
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
                                    f = along;
                                    h = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00f9\u00cc_\u0006\u00cc\u00f9\u00a3\u00d7\u008c\u00a3\u0081\u0013A\u0098\u0096\u00f3";
                                 k = "\u00f9\u00cc_\u0006\u00cc\u00f9\u00a3\u00d7\u008c\u00a3\u0081\u0013A\u0098\u0096\u00f3".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "s&Xv\u009f0\u00a2\u00c3\u00b8\u008c\u00b6\u00cd=\u00de\u00c9\u00998\u00f7\u00cb\u00b09mM@\u00ac\u00e0\u0015T\u00185?\u0000\u0018D)lH'\u0002\u00d3\u00f8\u0089,\u0098v\u00b3\u0097l\tRq\n\u0006\u00e94\u00a3=";
                  l1 = "s&Xv\u009f0\u00a2\u00c3\u00b8\u008c\u00b6\u00cd=\u00de\u00c9\u00998\u00f7\u00cb\u00b09mM@\u00ac\u00e0\u0015T\u00185?\u0000\u0018D)lH'\u0002\u00d3\u00f8\u0089,\u0098v\u00b3\u0097l\tRq\n\u0006\u00e94\u00a3="
                     .length();
                  c0 = ' ';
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 42;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z9", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String sx = a(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/z9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6203;
      if (h[ix] == null) {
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
         long j = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z9", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/z9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
