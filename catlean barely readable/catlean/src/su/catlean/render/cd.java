package su.catlean.render;

import com.mojang.blaze3d.buffers.Std140Builder;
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

public final class cd implements DynamicUniform {
   private final float T;
   private final float a;
   private final float h;
   private static final long b = xf.a(-981631032405020895L, 6180556638370169268L, MethodHandles.lookup().lookupClass()).a(94151271759139L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;

   public cd(float var1, float var2, float var3) {
      this.T = var1;
      this.a = var2;
      this.h = var3;
   }

   public final float V() {
      return this.T;
   }

   public final float k() {
      return this.a;
   }

   public final float z() {
      return this.h;
   }

   public void write(@NotNull ByteBuffer var1) {
      long ix = b ^ 108075808713483L;
      Intrinsics.checkNotNullParameter(var1, a<"w">(26791, 5169353096383935034L ^ ix));
      Std140Builder.intoBuffer(var1).putVec2(this.T, this.a).putFloat(this.h);
   }

   public final float d() {
      return this.T;
   }

   public final float a() {
      return this.a;
   }

   public final float C() {
      return this.h;
   }

   @NotNull
   public final cd T(float var1, float var2, float var3) {
      return new cd(var1, var2, var3);
   }

   public static cd o(cd var0, float var1, float var2, long var3, float var5, int var6, Object var7) {
      var3 = b ^ var3;
      int[] aint = xm.a<"m">(8338716138103750964L, var3);

      int ix;
      label41: {
         label40: {
            try {
               ix = var6 & 1;
               if (aint == null) {
                  break label41;
               }

               if (ix == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 8287430153801012306L, var3);
            }

            var1 = var0.T;
         }

         ix = var6 & 2;
      }

      label32: {
         label31: {
            try {
               if (aint == null) {
                  break label32;
               }

               if (ix == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 8287430153801012306L, var3);
            }

            var2 = var0.a;
         }

         ix = var6 & 4;
      }

      if (ix != 0) {
         var5 = var0.h;
      }

      return var0.T(var1, var2, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = b ^ 78157870114480L;
      float fx = this.h;
      float f1 = this.a;
      float f2 = this.T;
      return a<"w">(20880, 5651773197824902839L ^ ix) + f2 + a<"w">(9491, 2551757348970246710L ^ ix) + f1 + a<"w">(14787, 8037036122866855655L ^ ix) + fx + ")";
   }

   @Override
   public int hashCode() {
      long ix = b ^ 134750446861862L;
      int j = Float.hashCode(this.T);
      j = j * b<"q">(1620, 7186966456466704251L ^ ix) + Float.hashCode(this.a);
      return j * b<"q">(16871, 1753299965085991113L ^ ix) + Float.hashCode(this.h);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cd.txt]
   }

   static {
      long i1 = b ^ 96397990157918L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k1 = 0;
      String s1 = "\u00abRz,q\u00d5=i\u00fb#\u00c5\u0089<\u00f0`\u00938\u00dd\u0002\u001b\u0017\u00a5u-\u00ff\u001a8I\u00d1\u00d5)\u00d3X\u00d0\u00e1\u00bb\u0000w\u00aa\u00f0\"o\u007f\u00bf\u001c\u00e93\u00efM\u00f1\u00dd+S\u00f7\u00ca\u00ec\u0019\u00cd\u001ci\u00fd\u0088\u0082\u00a5\u0084.5\u00b4\u0007:\u00a6/y";
      int l1 = "\u00abRz,q\u00d5=i\u00fb#\u00c5\u0089<\u00f0`\u00938\u00dd\u0002\u001b\u0017\u00a5u-\u00ff\u001a8I\u00d1\u00d5)\u00d3X\u00d0\u00e1\u00bb\u0000w\u00aa\u00f0\"o\u007f\u00bf\u001c\u00e93\u00efM\u00f1\u00dd+S\u00f7\u00ca\u00ec\u0019\u00cd\u001ci\u00fd\u0088\u0082\u00a5\u0084.5\u00b4\u0007:\u00a6/y"
         .length();
      char c0 = 16;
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
                     c = astring;
                     d = new String[4];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u00eb/\u0082\u001a\u00c66Z&\u0083|\u00bd\u00ca\u00e0\u0080\u00e6\u00a7";
                     int k = "\u00eb/\u0082\u001a\u00c66Z&\u0083|\u00bd\u00ca\u00e0\u0080\u00e6\u00a7".length();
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

                     f = along;
                     g = new Integer[2];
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

                  s1 = "\u0015\u0001\u00cf\u008e:\u00cf\u00971z\u0007\u00c3w\u00baA@\u00a2~g\u00ac\u001a\u00b2y\u000f\u00f8( V\u00f6\u0006\u00be\u00ec\u00c9\u008e\u00a6p\u00ad\u001a.\u00e1\u00fe\u00a9']\u00a43g\u00fcku\u00f2\u0094\u00d2}\u001e\u00b6xD\u00b8~\u00a0;\u0094\u009aY\u00f3";
                  l1 = "\u0015\u0001\u00cf\u008e:\u00cf\u00971z\u0007\u00c3w\u00baA@\u00a2~g\u00ac\u001a\u00b2y\u000f\u00f8( V\u00f6\u0006\u00be\u00ec\u00c9\u008e\u00a6p\u00ad\u001a.\u00e1\u00fe\u00a9']\u00a43g\u00fcku\u00f2\u0094\u00d2}\u001e\u00b6xD\u00b8~\u00a0;\u0094\u009aY\u00f3"
                     .length();
                  c0 = 24;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2131;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/cd", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/cd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1740;
      if (g[ix] == null) {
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
            throw new RuntimeException("su/catlean/cd", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/cd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
