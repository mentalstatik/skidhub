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

public final class zm {
   @NotNull
   private final z b;
   @NotNull
   private final Matrix3x2f q;
   private final float J;
   private final float W;
   private final float N;
   private final float d;
   private final float F;
   private static final long a = xf.a(3449414267729716551L, -9060008967277304113L, MethodHandles.lookup().lookupClass()).a(89931215862197L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public zm(@NotNull z var1, @NotNull Matrix3x2f var2, float var3, float var4, long var5, float var7, float var8, float var9) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"s">(24702, 4191979406376699771L ^ var5));
      Intrinsics.checkNotNullParameter(var2, "m");
      super();
      this.b = var1;
      this.q = var2;
      this.J = var3;
      this.W = var4;
      this.N = var7;
      this.d = var8;
      this.F = var9;
   }

   @NotNull
   public final z l() {
      return this.b;
   }

   @NotNull
   public final Matrix3x2f g() {
      return this.q;
   }

   public final float e() {
      return this.J;
   }

   public final float v() {
      return this.W;
   }

   public final float N() {
      return this.N;
   }

   public final float B() {
      return this.d;
   }

   public final float Z() {
      return this.F;
   }

   @NotNull
   public final z Y() {
      return this.b;
   }

   @NotNull
   public final Matrix3x2f Q() {
      return this.q;
   }

   public final float F() {
      return this.J;
   }

   public final float O() {
      return this.W;
   }

   public final float s() {
      return this.N;
   }

   public final float b() {
      return this.d;
   }

   public final float f() {
      return this.F;
   }

   @NotNull
   public final zm w(@NotNull z var1, @NotNull Matrix3x2f var2, float var3, float var4, float var5, long var6, float var8, float var9) {
      var6 = a ^ var6;
      long ix = var6 ^ 72390859929504L;
      Intrinsics.checkNotNullParameter(var1, a<"s">(6317, 8044374948229136445L ^ var6));
      Intrinsics.checkNotNullParameter(var2, "m");
      return new zm(var1, var2, var3, var4, ix, var5, var8, var9);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/zm.txt]
   public static zm l(zm var0, z var1, Matrix3x2f var2, float var3, float var4, float var5, float var6, float var7, int var8, long var9, Object var11) {
      var9 = a ^ var9;
      long ix = var9 ^ 98248888713781L;
      String s = xm.a<"m">(8493102954526853166L, var9);

      int j;
      label137: {
         label136: {
            try {
               j = var8 & 1;
               if (s == null) {
                  break label137;
               }

               if (j == 0) {
                  break label136;
               }
            } catch (NumberFormatException numberformatexception9) {
               throw xm.a<"m">(numberformatexception9, 8370603376559674156L, var9);
            }

            var1 = var0.b;
         }

         j = var8 & 2;
      }

      String s1;
      label128: {
         label127: {
            label126: {
               try {
                  s1 = s;
                  if (var9 <= 0L) {
                     break label128;
                  }

                  if (s == null) {
                     break label127;
                  }

                  if (j == 0) {
                     break label126;
                  }
               } catch (NumberFormatException numberformatexception8) {
                  throw xm.a<"m">(numberformatexception8, 8370603376559674156L, var9);
               }

               var2 = var0.q;
            }

            j = var8 & 4;
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception3) {
            throw xm.a<"m">(numberformatexception3, 8370603376559674156L, var9);
         }
      }

      label115: {
         label114: {
            label113: {
               try {
                  if (var9 < 0L) {
                     break label115;
                  }

                  if (s1 == null) {
                     break label114;
                  }

                  if (j == 0) {
                     break label113;
                  }
               } catch (NumberFormatException numberformatexception7) {
                  throw xm.a<"m">(numberformatexception7, 8370603376559674156L, var9);
               }

               var3 = var0.J;
            }

            j = var8 & b<"n">(19219, 4999605257630614480L ^ var9);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, 8370603376559674156L, var9);
         }
      }

      label102: {
         label101: {
            label100: {
               try {
                  if (var9 < 0L) {
                     break label102;
                  }

                  if (s1 == null) {
                     break label101;
                  }

                  if (j == 0) {
                     break label100;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, 8370603376559674156L, var9);
               }

               var4 = var0.W;
            }

            j = var8 & b<"n">(21280, 5474183552856660961L ^ var9);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 8370603376559674156L, var9);
         }
      }

      label89: {
         label88: {
            label87: {
               try {
                  if (var9 < 0L) {
                     break label89;
                  }

                  if (s1 == null) {
                     break label88;
                  }

                  if (j == 0) {
                     break label87;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, 8370603376559674156L, var9);
               }

               var5 = var0.N;
            }

            j = var8 & b<"n">(9459, 4327092988315298871L ^ var9);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 8370603376559674156L, var9);
         }
      }

      label76: {
         label75: {
            try {
               if (s1 == null) {
                  break label76;
               }

               if (j == 0) {
                  break label75;
               }
            } catch (NumberFormatException numberformatexception4) {
               throw xm.a<"m">(numberformatexception4, 8370603376559674156L, var9);
            }

            var6 = var0.d;
         }

         j = var8 & b<"n">(9107, 1143877100382743379L ^ var9);
      }

      if (j != 0) {
         var7 = var0.F;
      }

      return var0.w(var1, var2, var3, var4, var5, ix, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 72512059076102L;
      float fx = this.F;
      float f1 = this.d;
      float f2 = this.N;
      float f3 = this.W;
      float f4 = this.J;
      Matrix3x2f matrix3x2f = this.q;
      z z = this.b;
      return a<"s">(18116, 5646563429318297275L ^ ix)
         + z
         + a<"s">(18590, 8071469777871800551L ^ ix)
         + matrix3x2f
         + a<"s">(17354, 2639155293838902194L ^ ix)
         + f4
         + a<"s">(20135, 4425498698762194644L ^ ix)
         + f3
         + a<"s">(27713, 163939757984590906L ^ ix)
         + f2
         + a<"s">(26493, 7785236358364833536L ^ ix)
         + f1
         + a<"s">(31400, 3415832498707118806L ^ ix)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 6994566551479L;
      int j = this.b.hashCode();
      xm.a<"m">(-7025405948863175821L, ix);
      j = j * b<"n">(9285, 330603858022598621L ^ ix) + this.q.hashCode();
      j = j * b<"n">(26012, 2714903039605261827L ^ ix) + Float.hashCode(this.J);
      j = j * b<"n">(26012, 2714903039605261827L ^ ix) + Float.hashCode(this.W);
      j = j * b<"n">(26012, 2714903039605261827L ^ ix) + Float.hashCode(this.N);
      j = j * b<"n">(26012, 2714903039605261827L ^ ix) + Float.hashCode(this.d);
      j = j * b<"n">(26012, 2714903039605261827L ^ ix) + Float.hashCode(this.F);

      try {
         if (xm.a<"m">(-7039398343153473452L, ix) == 0) {
            xm.a<"m">("TQCT4", -7037253004241018389L, ix);
         }

         return j;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6955961586490361743L, ix);
      }
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zm.txt]
   }

   static {
      long i1 = a ^ 113581567272279L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/zm/1.txt>";
      int l1 = 611 /* encrypted table #0, raw/blobs/zm/0.txt */;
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
                     c = astring;
                     e = new String[9];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "\u0093\u0001\u0084\u00b5\u00e7\u00f7 ;s\u00a9U\u00f7\u00d1w\u00f7\u00d2\u001c8\u00c9Z\u00ccl7\u0005l\u00e4_P\u0015\u0092D-";
                     int k = "\u0093\u0001\u0084\u00b5\u00e7\u00f7 ;s\u00a9U\u00f7\u00d1w\u00f7\u00d2\u001c8\u00c9Z\u00ccl7\u0005l\u00e4_P\u0015\u0092D-"
                        .length();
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
                                    g = along;
                                    h = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "X\u00faQJ\u0016\u0090\u00e5h\u00f1.\u00cec`B\u00cb\u00c1";
                                 k = "X\u00faQJ\u0016\u0090\u00e5h\u00f1.\u00cec`B\u00cb\u00c1".length();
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

                  s1 = "\u00d2T7C\\\u00d2\u00cbh\u009d]\u00ee+_#1\u00d7\u0010\u00ddV\u0000Yp\u0010\b\u00acJ\u00d0\u00e1\u0083O\u0085+\"";
                  l1 = "\u00d2T7C\\\u00d2\u00cbh\u009d]\u00ee+_#1\u00d7\u0010\u00ddV\u0000Yp\u0010\b\u00acJ\u00d0\u00e1\u0083O\u0085+\"".length();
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9806;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zm", exception);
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
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/zm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15385;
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
         long j = g[ix];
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
            throw new RuntimeException("su/catlean/zm", exception);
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
         throw new RuntimeException("su/catlean/zm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
