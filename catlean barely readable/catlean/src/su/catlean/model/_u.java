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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.net.su;

public final class _u {
   @NotNull
   private final Matrix3x2f u;
   private final float L;
   private final float F;
   private final float i;
   private final float C;
   private final float j;
   private static final long a = xf.a(-341581479054040000L, -7663356744134321632L, MethodHandles.lookup().lookupClass()).a(222224884594730L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public _u(@NotNull Matrix3x2f var1, float var2, float var3, float var4, float var5, float var6) {
      Intrinsics.checkNotNullParameter(var1, "m");
      super();
      this.u = var1;
      this.L = var2;
      this.F = var3;
      this.i = var4;
      this.C = var5;
      this.j = var6;
   }

   @NotNull
   public final Matrix3x2f a() {
      return this.u;
   }

   public final float r() {
      return this.L;
   }

   public final float k() {
      return this.F;
   }

   public final float G() {
      return this.i;
   }

   public final float y() {
      return this.C;
   }

   public final float b() {
      return this.j;
   }

   @NotNull
   public final Matrix3x2f m() {
      return this.u;
   }

   public final float S() {
      return this.L;
   }

   public final float z() {
      return this.F;
   }

   public final float v() {
      return this.i;
   }

   public final float q() {
      return this.C;
   }

   public final float X() {
      return this.j;
   }

   @NotNull
   public final _u X(@NotNull Matrix3x2f var1, float var2, float var3, float var4, float var5, float var6) {
      Intrinsics.checkNotNullParameter(var1, "m");
      return new _u(var1, var2, var3, var4, var5, var6);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/_u.txt]
   public static _u B(_u var0, Matrix3x2f var1, float var2, float var3, float var4, float var5, float var6, int var7, Object var8, long var9) {
      var9 = a ^ var9;
      String s = xm.a<"m">(-8961164639460770224L, var9);

      int ix;
      label113: {
         label112: {
            try {
               ix = var7 & 1;
               if (s == null) {
                  break label113;
               }

               if (ix == 0) {
                  break label112;
               }
            } catch (NumberFormatException numberformatexception7) {
               throw xm.a<"m">(numberformatexception7, -8984670661199359976L, var9);
            }

            var1 = var0.u;
         }

         ix = var7 & 2;
      }

      String s1;
      label104: {
         label103: {
            label102: {
               try {
                  s1 = s;
                  if (var9 <= 0L) {
                     break label104;
                  }

                  if (s == null) {
                     break label103;
                  }

                  if (ix == 0) {
                     break label102;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, -8984670661199359976L, var9);
               }

               var2 = var0.L;
            }

            ix = var7 & 4;
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -8984670661199359976L, var9);
         }
      }

      label91: {
         label90: {
            label89: {
               try {
                  if (var9 < 0L) {
                     break label91;
                  }

                  if (s1 == null) {
                     break label90;
                  }

                  if (ix == 0) {
                     break label89;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, -8984670661199359976L, var9);
               }

               var3 = var0.F;
            }

            ix = var7 & b<"r">(27083, 3077601815669366010L ^ var9);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -8984670661199359976L, var9);
         }
      }

      label78: {
         label77: {
            label76: {
               try {
                  if (var9 <= 0L) {
                     break label78;
                  }

                  if (s1 == null) {
                     break label77;
                  }

                  if (ix == 0) {
                     break label76;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, -8984670661199359976L, var9);
               }

               var4 = var0.i;
            }

            ix = var7 & b<"r">(19846, 1512461812985755829L ^ var9);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -8984670661199359976L, var9);
         }
      }

      label65: {
         label64: {
            try {
               if (s1 == null) {
                  break label65;
               }

               if (ix == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -8984670661199359976L, var9);
            }

            var5 = var0.C;
         }

         ix = var7 & b<"r">(12086, 3417988888256879107L ^ var9);
      }

      if (ix != 0) {
         var6 = var0.j;
      }

      return var0.X(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 69939705766273L;
      float fx = this.j;
      float f1 = this.C;
      float f2 = this.i;
      float f3 = this.F;
      float f4 = this.L;
      Matrix3x2f matrix3x2f = this.u;
      return a<"q">(30865, 38676467398712538L ^ ix)
         + matrix3x2f
         + a<"q">(21765, 496111152877809999L ^ ix)
         + f4
         + a<"q">(810, 3227802434250565478L ^ ix)
         + f3
         + a<"q">(12272, 7941986281624751037L ^ ix)
         + f2
         + a<"q">(24377, 8361562530884565878L ^ ix)
         + f1
         + a<"q">(16852, 9209100793247770010L ^ ix)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 66676130492220L;
      int jx = this.u.hashCode();
      jx = jx * b<"r">(4673, 3898431314794397153L ^ ix) + Float.hashCode(this.L);
      jx = jx * b<"r">(21374, 8997130586581105884L ^ ix) + Float.hashCode(this.F);
      jx = jx * b<"r">(21374, 8997130586581105884L ^ ix) + Float.hashCode(this.i);
      jx = jx * b<"r">(21374, 8997130586581105884L ^ ix) + Float.hashCode(this.C);
      return jx * b<"r">(21374, 8997130586581105884L ^ ix) + Float.hashCode(this.j);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_u.txt]
   }

   static {
      long i1 = a ^ 24520615274617L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int k1 = 0;
      String s1 = "\u00a2\u00bf\u00b9_Z!?\u00a2\u00c85\u00bc\u00ac!\u00aa^F\u0010\u0007i\u00eb\u00d0\u00c5\u00abg\u001d\u001e\f7\u0000\u00a4\u00da\u00e54\u0010uw\u00d6\u00ca\r\u001e\u00af%\u008c<ui\u008d9\u00a2\u00d9\u0010g\u0017\u00e1)\u0098?\u00e5%\u00db\u00d9\u0097\u00169\u0005\u00fa\u0086";
      int l1 = "\u00a2\u00bf\u00b9_Z!?\u00a2\u00c85\u00bc\u00ac!\u00aa^F\u0010\u0007i\u00eb\u00d0\u00c5\u00abg\u001d\u001e\f7\u0000\u00a4\u00da\u00e54\u0010uw\u00d6\u00ca\r\u001e\u00af%\u008c<ui\u008d9\u00a2\u00d9\u0010g\u0017\u00e1)\u0098?\u00e5%\u00db\u00d9\u0097\u00169\u0005\u00fa\u0086"
         .length();
      char c0 = 16;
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
                     c = new String[6];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "\u0013'Y\u00f6\u0004\u001e]\u00fa\u00ea\u0099\u00d3^\u0018d\u00caF\u0087m1\u00d9\u00c7\u0003\u00fc\u00fd";
                     int k = "\u0013'Y\u00f6\u0004\u001e]\u00fa\u00ea\u0099\u00d3^\u0018d\u00caF\u0087m1\u00d9\u00c7\u0003\u00fc\u00fd".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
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

                                 s = "n\u00c3\u0091\u00bcM\u0083K\u009a\u00be)U\u00d49\u00bf\u008a#";
                                 k = "n\u00c3\u0091\u00bcM\u0083K\u009a\u00be)U\u00d49\u00bf\u008a#".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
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

                  s1 = "\u009e;7/-\u00ad\u00c7\u0081HHr6\u00bc\u00b6\u0084b_\u009c\u001c\u00aa\u0085\u00b73\u00e8\u00fb\u00f3\u00d5A\u009eRi\u00ee\u00f5\u00ca\u0002\u00d8\u00d1\u00d2\u00169\u0010\u00bbO\u0092\u001b\u00ce\u0082\u00bf\u00f1\u00b2\u00fd\u00eb\u0007\u0099\u00af4\u00ce";
                  l1 = "\u009e;7/-\u00ad\u00c7\u0081HHr6\u00bc\u00b6\u0084b_\u009c\u001c\u00aa\u0085\u00b73\u00e8\u00fb\u00f3\u00d5A\u009eRi\u00ee\u00f5\u00ca\u0002\u00d8\u00d1\u00d2\u00169\u0010\u00bbO\u0092\u001b\u00ce\u0082\u00bf\u00f1\u00b2\u00fd\u00eb\u0007\u0099\u00af4\u00ce"
                     .length();
                  c0 = '(';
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
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12999;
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
            throw new RuntimeException("su/catlean/_u", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = a(ix, jx);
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
         throw new RuntimeException("su/catlean/_u" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14230;
      if (f[ix] == null) {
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
         long jx = e[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/_u", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[ix] = k;
      }

      return f[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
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
         throw new RuntimeException("su/catlean/_u" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
