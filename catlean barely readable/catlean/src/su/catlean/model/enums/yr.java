package su.catlean.model.enums;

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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public enum yr {
   @NotNull
   private final Function1 B;
   public static final yr LINEAR;
   public static final yr IN_QUAD;
   public static final yr OUT_QUAD;
   public static final yr IN_OUT_QUAD;
   public static final yr IN_CUBIC;
   public static final yr OUT_CUBIC;
   public static final yr IN_QUART;
   public static final yr OUT_QUART;
   public static final yr IN_OUT_QUART;
   public static final yr IN_QUINT;
   public static final yr OUT_QUINT;
   public static final yr IN_OUT_QUINT;
   public static final yr IN_SINE;
   public static final yr OUT_SINE;
   public static final yr IN_OUT_SINE;
   public static final yr IN_EXPO;
   public static final yr OUT_EXPO;
   public static final yr IN_OUT_EXPO;
   public static final yr IN_CIRC;
   public static final yr OUT_CIRC;
   public static final yr IN_OUT_CIRC;
   public static final yr SIGMOID;
   public static final yr SIGMOID_2;
   public static final yr SIGMOID_3;
   public static final yr SIGMOID_4;
   public static final yr SIGMOID_5;
   public static final yr SIGMOID_6;
   public static final yr SIGMOID_7;
   public static final yr OUT_ELASTIC;
   public static final yr IN_BACK;
   public static final yr OUT_BACK;
   public static final yr DECELERATE;
   public static final yr IN_OUT_CUBIC;
   private static String[] L;
   private static final long a = xf.a(-2652266083257848797L, -5886508579325240206L, MethodHandles.lookup().lookupClass()).a(2332613341209L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private yr(Function1 var3) {
      this.B = var3;
   }

   @NotNull
   public final Function1 Q() {
      return this.B;
   }

   @NotNull
   public static EnumEntries w() {
      return U;
   }

   private static final double I(double var0) {
      return var0;
   }

   private static final double Y(double var0) {
      return Math.pow(var0, 2);
   }

   private static final double r(double var0) {
      return var0 * (2 - var0);
   }

   private static final double H(double param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yr.txt]
   }

   private static final double l(double var0) {
      return Math.pow(var0, 3);
   }

   private static final double d(double var0) {
      return Math.pow(var0 - 1, 3) + 1;
   }

   private static final double X(double var0) {
      return Math.pow(var0, 4);
   }

   private static final double N(double var0) {
      return 1 - Math.pow(var0 - 1, 4);
   }

   private static final double K(double param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yr.txt]
   }

   private static final double M(double var0) {
      return Math.pow(var0, 5);
   }

   private static final double S(double var0) {
      return 1 + Math.pow(var0 - 1, 5);
   }

   private static final double u(double param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yr.txt]
   }

   private static final double t(double var0) {
      return 1 - Math.cos(var0 * Math.PI / 2);
   }

   private static final double f(double var0) {
      return Math.sin(var0 * Math.PI / 2);
   }

   private static final double j(double var0) {
      return 1 - Math.cos(Math.PI * var0 / 2);
   }

   private static final double D(double var0) {
      long i = a ^ 74131848622817L;
      String[] astring = xm.a<"m">(1819624372140497115L, i);

      int j;
      label34: {
         label33: {
            try {
               double d0;
               j = (d0 = var0 - 0.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1);
               if (astring == null) {
                  break label34;
               }

               if (!j) {
                  break label33;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 1868314019469957543L, i);
            }

            j = 0;
            break label34;
         }

         j = 1;
      }

      try {
         if (j) {
            return 0.0;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1868314019469957543L, i);
      }

      return Math.pow(2.0, a<"c">(26883, 4596398016958059266L ^ i) * var0 - a<"c">(26883, 4596398016958059266L ^ i));
   }

   private static final double F(double var0) {
      long i = a ^ 7072944707194L;
      String[] astring = xm.a<"m">(-4765969785839649728L, i);

      int j;
      label34: {
         label33: {
            try {
               double d0;
               j = (d0 = var0 - 1.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1);
               if (astring == null) {
                  break label34;
               }

               if (!j) {
                  break label33;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -4794415293223387844L, i);
            }

            j = 0;
            break label34;
         }

         j = 1;
      }

      try {
         if (j) {
            return 1.0;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4794415293223387844L, i);
      }

      return 1 - Math.pow(2.0, a<"c">(31249, 4699279754595787911L ^ i) * var0);
   }

   private static final double q(double param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yr.txt]
   }

   private static final double J(double var0) {
      return 1 - Math.sqrt(1 - Math.pow(var0, 2));
   }

   private static final double R(double var0) {
      return Math.sqrt(1 - Math.pow(var0 - 1, 2));
   }

   private static final double W(double var0) {
      long i = a ^ 27669828153217L;
      String[] astring = xm.a<"m">(-4314236239175481925L, i);

      label31: {
         double d2;
         double d3;
         label22: {
            try {
               d2 = var0;
               d3 = 0.5;
               if (astring == null) {
                  break label22;
               }

               if (var0 < 0.5) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -4283539015163689785L, i);
            }

            d2 = -2.0F * var0;
            d3 = 2.0F;
         }

         double d1 = d2 + d3;
         return (Math.sqrt(1.0F - d1 * d1) + 1.0F) / 2.0F;
      }

      double d0 = 2.0F * var0;
      return (1.0F - Math.sqrt(1.0F - d0 * d0)) / 2.0F;
   }

   private static final double v(double var0) {
      double d0 = 10.0;
      return 1 / (1 + Math.exp(-d0 * (var0 - 0.5)));
   }

   private static final double V(double var0) {
      double d0 = 8.0;
      return 1 / (1 + Math.exp(-d0 * (var0 - 0.5)));
   }

   private static final double g(double var0) {
      double d0 = 12.0;
      return 1 / (1 + Math.exp(-d0 * (var0 - 0.5)));
   }

   private static final double C(double var0) {
      double d0 = 6.0;
      return 1 / (1 + Math.exp(-d0 * (var0 - 0.5)));
   }

   private static final double U(double var0) {
      double d0 = 14.0;
      return 1 / (1 + Math.exp(-d0 * (var0 - 0.5)));
   }

   private static final double h(double var0) {
      double d0 = 4.0;
      return 1 / (1 + Math.exp(-d0 * (var0 - 0.5)));
   }

   private static final double P(double var0) {
      double d0 = 16.0;
      return 1 / (1 + Math.exp(-d0 * (var0 - 0.5)));
   }

   private static final double A(double var0) {
      long i = a ^ 86517408271203L;
      String[] astring1 = xm.a<"m">(-2251070313289735847L, i);
      double d0 = var0;
      String[] astring = astring1;

      label61: {
         label60: {
            try {
               double d1;
               j = (d1 = d0 - 0.0) == 0.0 ? 0 : (d1 < 0.0 ? -1 : 1);
               if (astring == null) {
                  break label61;
               }

               if (!j) {
                  break label60;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -2274431677872709595L, i);
            }

            j = 0;
            break label61;
         }

         j = 1;
      }

      try {
         if (j) {
            return 0.0;
         }
      } catch (NumberFormatException numberformatexception2) {
         throw xm.a<"m">(numberformatexception2, -2274431677872709595L, i);
      }

      label45: {
         label44: {
            try {
               double d2;
               k = (d2 = d0 - 1.0) == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
               if (astring == null) {
                  break label45;
               }

               if (!k) {
                  break label44;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -2274431677872709595L, i);
            }

            k = 0;
            break label45;
         }

         k = 1;
      }

      try {
         if (k) {
            return 1.0;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2274431677872709595L, i);
      }

      return Math.pow(2.0, a<"c">(5075, 7342887651169882216L ^ i) * var0)
            * Math.sin((var0 * a<"c">(21039, 8261008153244406179L ^ i) - 0.75) * (Math.PI * 2.0 / 3.0))
            * 0.5
         + 1;
   }

   private static final double Q(double var0) {
      return 2.70158 * Math.pow(var0, 3) - 1.70158 * Math.pow(var0, 2);
   }

   private static final double B(double var0) {
      return 1 + 2.70158 * Math.pow(var0 - 1, 3) + 1.70158 * Math.pow(var0 - 1, 2);
   }

   private static final double T(double var0) {
      return 1 - Math.pow(var0 - 1, 2);
   }

   private static final double L(double param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yr.txt]
   }

   static {
      long l1 = a ^ 131207523210750L;
      long i2 = l1 ^ 40908002735723L;
      if (xm.a<"m">(-117183197065560124L, l1) == null) {
         xm.a<"m">(new String[4], -77640489762284846L, l1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[33];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/yr/2.txt>";
      int k1 = 1937 /* encrypted table #0, raw/blobs/yr/0.txt */;
      char c0 = '\b';
      int j2 = -1;

      label58:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     d = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[58];
                     int j = 0;
                     String s = "<encrypted string table #3 — raw/blobs/yr/3.txt>";
                     int k = 1865 /* encrypted table #1, raw/blobs/yr/1.txt */;
                     byte b0 = 0;

                     label40:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = j++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= k) {
                                    b = along;
                                    c = new Integer[58];
                                    LINEAR = new yr(yr::I);
                                    IN_QUAD = new yr(yr::Y);
                                    OUT_QUAD = new yr(yr::r);
                                    IN_OUT_QUAD = new yr(yr::H);
                                    IN_CUBIC = new yr(yr::l);
                                    OUT_CUBIC = new yr(yr::d);
                                    IN_QUART = new yr(yr::X);
                                    OUT_QUART = new yr(yr::N);
                                    IN_OUT_QUART = new yr(yr::K);
                                    IN_QUINT = new yr(yr::M);
                                    OUT_QUINT = new yr(yr::S);
                                    IN_OUT_QUINT = new yr(yr::u);
                                    IN_SINE = new yr(yr::t);
                                    OUT_SINE = new yr(yr::f);
                                    IN_OUT_SINE = new yr(yr::j);
                                    IN_EXPO = new yr(yr::D);
                                    OUT_EXPO = new yr(yr::F);
                                    IN_OUT_EXPO = new yr(yr::q);
                                    IN_CIRC = new yr(yr::J);
                                    OUT_CIRC = new yr(yr::R);
                                    IN_OUT_CIRC = new yr(yr::W);
                                    SIGMOID = new yr(yr::v);
                                    SIGMOID_2 = new yr(yr::V);
                                    SIGMOID_3 = new yr(yr::g);
                                    SIGMOID_4 = new yr(yr::C);
                                    SIGMOID_5 = new yr(yr::U);
                                    SIGMOID_6 = new yr(yr::h);
                                    SIGMOID_7 = new yr(yr::P);
                                    OUT_ELASTIC = new yr(yr::A);
                                    IN_BACK = new yr(yr::Q);
                                    OUT_BACK = new yr(yr::B);
                                    DECELERATE = new yr(yr::T);
                                    IN_OUT_CUBIC = new yr(yr::L);
                                    U = EnumEntriesKt.enumEntries(y);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label40;
                                 }

                                 s = "%c\u008f\u0086j\u0098C\u001e\u0089\u00f8\u00eb\b\u00aer\u0090p";
                                 k = "%c\u008f\u0086j\u0098C\u001e\u0089\u00f8\u00eb\b\u00aer\u0090p".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label58;
                  }

                  s1 = "]\u009dR`u\u00c5kM rK\u009a\u00f6\u001fb\\\u0010\u00bb\u00afS\u007fA\u00d7\u0099\u0004\u0082\u00bc\u009c\u00ff\u0088\u00db\u007fR";
                  k1 = "]\u009dR`u\u00c5kM rK\u009a\u00f6\u001fb\\\u0010\u00bb\u00afS\u007fA\u00d7\u0099\u0004\u0082\u00bc\u009c\u00ff\u0088\u00db\u007fR"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   public static void v(String[] var0) {
      L = var0;
   }

   public static String[] v() {
      return L;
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

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 8737;
      if (c[i] == null) {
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
         long j = b[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])d.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/yr", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[i] = k;
      }

      return c[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/yr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
