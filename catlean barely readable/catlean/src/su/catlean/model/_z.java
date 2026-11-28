package su.catlean.model;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class _z {
   private final float K;
   private final float I;
   private final float p;
   private final float L;
   private static boolean d;
   private static final long a = xf.a(121866091383891480L, -6746655135221326183L, MethodHandles.lookup().lookupClass()).a(183186976870481L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public _z(float var1, float var2, float var3, float var4) {
      this.K = var1;
      this.I = var2;
      this.p = var3;
      this.L = var4;
   }

   public final float M() {
      return this.K;
   }

   public final float c() {
      return this.I;
   }

   public final float b() {
      return this.p;
   }

   public final float m() {
      return this.L;
   }

   public final float F() {
      return this.K;
   }

   public final float t() {
      return this.I;
   }

   public final float V() {
      return this.p;
   }

   public final float q() {
      return this.L;
   }

   @NotNull
   public final _z G(float var1, float var2, float var3, float var4) {
      return new _z(var1, var2, var3, var4);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/_z.txt]
   public static _z d(_z var0, float var1, int var2, float var3, short var4, float var5, float var6, int var7, Object var8, char var9) {
      long i = ((long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var9 << 48 >>> 48) ^ a;
      boolean flag = xm.a<"m">(-2527924495369070244L, i);

      int j;
      label65: {
         label64: {
            try {
               j = var7 & 1;
               if (!flag) {
                  break label65;
               }

               if (j == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -2540087628571936093L, i);
            }

            var1 = var0.K;
         }

         j = var7 & 2;
      }

      boolean flag1;
      label56: {
         label55: {
            label54: {
               try {
                  flag1 = flag;
                  if (var4 >= 0) {
                     break label56;
                  }

                  if (!flag) {
                     break label55;
                  }

                  if (j == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, -2540087628571936093L, i);
               }

               var3 = var0.I;
            }

            j = var7 & 4;
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -2540087628571936093L, i);
         }
      }

      label43: {
         label42: {
            try {
               if (!flag1) {
                  break label43;
               }

               if (j == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -2540087628571936093L, i);
            }

            var5 = var0.p;
         }

         j = var7 & b<"z">(30897, 887855109036036232L ^ i);
      }

      if (j != 0) {
         var6 = var0.L;
      }

      return var0.G(var1, var3, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 12132956981819L;
      float fx = this.L;
      float f1 = this.p;
      float f2 = this.I;
      float f3 = this.K;
      return a<"n">(26651, 1095241731696512692L ^ i)
         + f3
         + a<"n">(28902, 335367916013246026L ^ i)
         + f2
         + a<"n">(26439, 8729161592991597033L ^ i)
         + f1
         + a<"n">(7191, 771141924752636602L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 121553633741726L;
      int j = Float.hashCode(this.K);
      j = j * b<"z">(5364, 2945882648819529299L ^ i) + Float.hashCode(this.I);
      j = j * b<"z">(29137, 8508356699735561077L ^ i) + Float.hashCode(this.p);
      return j * b<"z">(29137, 8508356699735561077L ^ i) + Float.hashCode(this.L);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_z.txt]
   }

   public static void p(boolean var0) {
      d = var0;
   }

   public static boolean v() {
      return d;
   }

   public static boolean W() {
      boolean flag = v();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long l1 = a ^ 23435775039594L;
      xm.a<"m">(true, -4183845207873478501L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j1 = 0;
      String s1 = ".%\u0085dx\u0093Bg\u00d5\u00a4(\u0001\u000e$\u0005\u00ab\u0010\u00ba\r\u0093w\u0099\"\u00b1\u00eeo#X\u001e\u00fbR\u008b\u00c4";
      int k1 = ".%\u0085dx\u0093Bg\u00d5\u00a4(\u0001\u000e$\u0005\u00ab\u0010\u00ba\r\u0093w\u0099\"\u00b1\u00eeo#X\u001e\u00fbR\u008b\u00c4".length();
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[4];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u00a3&\u0015\u007f\u009b\u00fcfB0\u00fd\u00ca\u00f3\u00b8\u00f0&\u00bb\u001bn\u00ca\u009d\u0090\n\u00fe\r";
                     int k = "\u00a3&\u0015\u007f\u009b\u00fcfB0\u00fd\u00ca\u00f3\u00b8\u00f0&\u00bb\u001bn\u00ca\u009d\u0090\n\u00fe\r".length();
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
                     g = new Integer[3];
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

                  s1 = "\u008d\u0093\u000b\u00a2\u0001\u008b\u00e4\u00b7\u00b5\u0006\u0090\u00be\n\u00d5\b\u00c6^\u00a1\u00f1\u00ff\u00185\u0010\t\u0010\u00b2U9\u00ee!)_\u00f9\u00dd\u00ab\u00f5S=A\u00abS";
                  k1 = "\u008d\u0093\u000b\u00a2\u0001\u008b\u00e4\u00b7\u00b5\u0006\u0090\u00be\n\u00d5\b\u00c6^\u00a1\u00f1\u00ff\u00185\u0010\t\u0010\u00b2U9\u00ee!)_\u00f9\u00dd\u00ab\u00f5S=A\u00abS"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28672;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_z", exception);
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
         throw new RuntimeException("su/catlean/_z" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 30125;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_z", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/_z" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
