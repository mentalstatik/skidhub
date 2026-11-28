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

final class m_ {
   private final double H;
   private final double b;
   private final double Q;
   private final float J;
   private final float a;
   private static final long c = xf.a(-2761009253229676077L, -6626224413057143794L, MethodHandles.lookup().lookupClass()).a(264426147650549L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public m_(double var1, double var3, double var5, float var7, float var8) {
      this.H = var1;
      this.b = var3;
      this.Q = var5;
      this.J = var7;
      this.a = var8;
   }

   public final double X() {
      return this.H;
   }

   public final double M() {
      return this.b;
   }

   public final double u() {
      return this.Q;
   }

   public final float m() {
      return this.J;
   }

   public final float q() {
      return this.a;
   }

   public final double f() {
      return this.H;
   }

   public final double P() {
      return this.b;
   }

   public final double j() {
      return this.Q;
   }

   public final float o() {
      return this.J;
   }

   public final float k() {
      return this.a;
   }

   @NotNull
   public final m_ S(double var1, double var3, double var5, float var7, float var8) {
      return new m_(var1, var3, var5, var7, var8);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/m_.txt]
   public static m_ q(m_ var0, long var1, double var3, double var5, double var7, float var9, float var10, int var11, Object var12) {
      var1 = c ^ var1;
      String[] astring = xm.a<"m">(2906637429935770568L, var1);

      int j;
      label103: {
         label102: {
            try {
               j = var11 & 1;
               if (astring != null) {
                  break label103;
               }

               if (j == 0) {
                  break label102;
               }
            } catch (NumberFormatException numberformatexception6) {
               throw xm.a<"m">(numberformatexception6, 2937580908673285385L, var1);
            }

            var3 = var0.H;
         }

         j = var11 & 2;
      }

      String[] astring1;
      label94: {
         label93: {
            label92: {
               try {
                  astring1 = astring;
                  if (var1 <= 0L) {
                     break label94;
                  }

                  if (astring != null) {
                     break label93;
                  }

                  if (j == 0) {
                     break label92;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, 2937580908673285385L, var1);
               }

               var5 = var0.b;
            }

            j = var11 & 4;
         }

         try {
            astring1 = astring;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 2937580908673285385L, var1);
         }
      }

      label81: {
         label80: {
            label79: {
               try {
                  if (var1 < 0L) {
                     break label81;
                  }

                  if (astring1 != null) {
                     break label80;
                  }

                  if (j == 0) {
                     break label79;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, 2937580908673285385L, var1);
               }

               var7 = var0.Q;
            }

            j = var11 & b<"l">(10898, 6812426617344018024L ^ var1);
         }

         try {
            astring1 = astring;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 2937580908673285385L, var1);
         }
      }

      label68: {
         label67: {
            try {
               if (astring1 != null) {
                  break label68;
               }

               if (j == 0) {
                  break label67;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 2937580908673285385L, var1);
            }

            var9 = var0.J;
         }

         j = var11 & b<"l">(26856, 3467939357384639504L ^ var1);
      }

      if (j != 0) {
         var10 = var0.a;
      }

      try {
         m_ m_ = var0.S(var3, var5, var7, var9, var10);
         int ix = xm.a<"m">(2907337733453076242L, var1);
         if (var1 >= 0L) {
            if (ix == 0) {
               return m_;
            }

            ix = 4;
         }

         xm.a<"m">(new String[ix], 2995971210766551491L, var1);
         return m_;
      } catch (NumberFormatException numberformatexception2) {
         throw xm.a<"m">(numberformatexception2, 2937580908673285385L, var1);
      }
   }

   @NotNull
   @Override
   public String toString() {
      long ix = c ^ 101881736780728L;
      float fx = this.a;
      float f1 = this.J;
      double d0 = this.Q;
      double d1 = this.b;
      double d2 = this.H;
      return a<"i">(19070, 4418517499026744582L ^ ix)
         + d2
         + a<"i">(9617, 5924035497860287215L ^ ix)
         + d1
         + a<"i">(21538, 7139396531181501272L ^ ix)
         + d0
         + a<"i">(16095, 3802871490539966886L ^ ix)
         + f1
         + a<"i">(22769, 8275284640151779210L ^ ix)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = c ^ 121283085857912L;
      int k = Double.hashCode(this.H);
      String[] astring1 = xm.a<"m">(5104324314445800776L, ix);
      k = k * b<"l">(19599, 7971625377755746036L ^ ix) + Double.hashCode(this.b);
      k = k * b<"l">(26008, 3094951032178108385L ^ ix) + Double.hashCode(this.Q);
      String[] astring = astring1;
      k = k * b<"l">(26008, 3094951032178108385L ^ ix) + Float.hashCode(this.J);
      k = k * b<"l">(26008, 3094951032178108385L ^ ix) + Float.hashCode(this.a);
      if (astring != null) {
         int j = xm.a<"m">(5105024790885579154L, ix);
         xm.a<"m">(++j, 5104606043849084867L, ix);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/m_.txt]
   }

   static {
      long i1 = c ^ 105668486653764L;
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
      String s1 = "\u0011\u0097|\u00feE+F\u00b1NH\u009f\u00bf\u0007<\u00ab\u0088 \u0084@\u00b1\u007f\u001d\u0084P\u00f2\u00e0\u00c3\u009b$\u0001\u00f5.\u00f2\u008e\u00d0\u0010\u00c8{\u00c2\f\u00a1V\u00e5\u00d59x\u00e2\u00d2%\u0018|\u00d3zH\u00a3,]\u0012t\u00c9\u0014\u00b7\u00f0l\u0017S\u00bb9\u007f\u00846.\u00c3\u00e9";
      int l1 = "\u0011\u0097|\u00feE+F\u00b1NH\u009f\u00bf\u0007<\u00ab\u0088 \u0084@\u00b1\u007f\u001d\u0084P\u00f2\u00e0\u00c3\u009b$\u0001\u00f5.\u00f2\u008e\u00d0\u0010\u00c8{\u00c2\f\u00a1V\u00e5\u00d59x\u00e2\u00d2%\u0018|\u00d3zH\u00a3,]\u0012t\u00c9\u0014\u00b7\u00f0l\u0017S\u00bb9\u007f\u00846.\u00c3\u00e9"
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
                     d = astring;
                     e = new String[5];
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
                     String s = "M%*\u0089\u00c6\u00bf\u0006\u00de\u008a\u00b4\u0092(\u00f9\f\u00b8\u00f1";
                     int k = "M%*\u0089\u00c6\u00bf\u0006\u00de\u008a\u00b4\u0092(\u00f9\f\u00b8\u00f1".length();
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
                                    h = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00b3|#\u0010\u00cd\u001e\u00f4r\u0000\u00e7\u00e4\u00b6F\u00e8\u00b33";
                                 k = "\u00b3|#\u0010\u00cd\u001e\u00f4r\u0000\u00e7\u00e4\u00b6F\u00e8\u00b33".length();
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

                  s1 = "\u009ca\u00e8\u00d7\u00f4\u00af\u0012\rF<\u00d4N\n\u00fb\u00bb\u0092\u0010\u00fd\u00d1HvT\u0095{\u00d7\u000e\u00b1\u009f\u0015\u0081<y\u00e9";
                  l1 = "\u009ca\u00e8\u00d7\u00f4\u00af\u0012\rF<\u00d4N\n\u00fb\u00bb\u0092\u0010\u00fd\u00d1HvT\u0095{\u00d7\u000e\u00b1\u009f\u0015\u0081<y\u00e9"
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1874;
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
            throw new RuntimeException("su/catlean/m_", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/m_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17809;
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
            throw new RuntimeException("su/catlean/m_", exception);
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
         throw new RuntimeException("su/catlean/m_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
