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

public final class gh {
   private final double m;
   private final double i;
   private final double q;
   private final double Z;
   private final double u;
   private final double c;
   private static final long a = xf.a(4912577644302314765L, 4225389272837007256L, MethodHandles.lookup().lookupClass()).a(159072416839972L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public gh(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.m = var1;
      this.i = var3;
      this.q = var5;
      this.Z = var7;
      this.u = var9;
      this.c = var11;
   }

   public final double c() {
      return this.m;
   }

   public final double j() {
      return this.i;
   }

   public final double m() {
      return this.q;
   }

   public final double a() {
      return this.Z;
   }

   public final double E() {
      return this.u;
   }

   public final double J() {
      return this.c;
   }

   public final double Y() {
      return this.m;
   }

   public final double O() {
      return this.i;
   }

   public final double x() {
      return this.q;
   }

   public final double H() {
      return this.Z;
   }

   public final double n() {
      return this.u;
   }

   public final double v() {
      return this.c;
   }

   @NotNull
   public final gh l(double var1, double var3, double var5, double var7, double var9, double var11) {
      return new gh(var1, var3, var5, var7, var9, var11);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/gh.txt]
   public static gh V(gh var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, Object var14, long var15) {
      var15 = a ^ var15;
      String s = xm.a<"m">(-6652361006228187918L, var15);

      int ix;
      label113: {
         label112: {
            try {
               ix = var13 & 1;
               if (s == null) {
                  break label113;
               }

               if (ix == 0) {
                  break label112;
               }
            } catch (NumberFormatException numberformatexception7) {
               throw xm.a<"m">(numberformatexception7, -6672969772529323417L, var15);
            }

            var1 = var0.m;
         }

         ix = var13 & 2;
      }

      String s1;
      label104: {
         label103: {
            label102: {
               try {
                  s1 = s;
                  if (var15 <= 0L) {
                     break label104;
                  }

                  if (s == null) {
                     break label103;
                  }

                  if (ix == 0) {
                     break label102;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, -6672969772529323417L, var15);
               }

               var3 = var0.i;
            }

            ix = var13 & 4;
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -6672969772529323417L, var15);
         }
      }

      label91: {
         label90: {
            label89: {
               try {
                  if (var15 < 0L) {
                     break label91;
                  }

                  if (s1 == null) {
                     break label90;
                  }

                  if (ix == 0) {
                     break label89;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, -6672969772529323417L, var15);
               }

               var5 = var0.q;
            }

            ix = var13 & b<"n">(894, 5546252633638998705L ^ var15);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -6672969772529323417L, var15);
         }
      }

      label78: {
         label77: {
            label76: {
               try {
                  if (var15 <= 0L) {
                     break label78;
                  }

                  if (s1 == null) {
                     break label77;
                  }

                  if (ix == 0) {
                     break label76;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, -6672969772529323417L, var15);
               }

               var7 = var0.Z;
            }

            ix = var13 & b<"n">(27322, 4829792946950699894L ^ var15);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -6672969772529323417L, var15);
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
               throw xm.a<"m">(numberformatexception3, -6672969772529323417L, var15);
            }

            var9 = var0.u;
         }

         ix = var13 & b<"n">(12138, 363439382413590176L ^ var15);
      }

      if (ix != 0) {
         var11 = var0.c;
      }

      return var0.l(var1, var3, var5, var7, var9, var11);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 53241857352011L;
      double d0 = this.c;
      double d1 = this.u;
      double d2 = this.Z;
      double d3 = this.q;
      double d4 = this.i;
      double d5 = this.m;
      return a<"m">(24558, 3451950498534239128L ^ ix)
         + d5
         + a<"m">(30971, 232493468935163023L ^ ix)
         + d4
         + a<"m">(946, 8296486560375109575L ^ ix)
         + d3
         + a<"m">(12301, 5189448426487334010L ^ ix)
         + d2
         + a<"m">(8046, 498509312915663646L ^ ix)
         + d1
         + a<"m">(20896, 5987336133731263953L ^ ix)
         + d0
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 137255670125190L;
      int j = Double.hashCode(this.m);
      j = j * b<"n">(624, 547419158275883320L ^ ix) + Double.hashCode(this.i);
      j = j * b<"n">(25332, 766471645273842111L ^ ix) + Double.hashCode(this.q);
      j = j * b<"n">(25332, 766471645273842111L ^ ix) + Double.hashCode(this.Z);
      j = j * b<"n">(25332, 766471645273842111L ^ ix) + Double.hashCode(this.u);
      return j * b<"n">(25332, 766471645273842111L ^ ix) + Double.hashCode(this.c);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gh.txt]
   }

   static {
      long i1 = a ^ 27359245729025L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/gh/1.txt>";
      int l1 = 640 /* encrypted table #0, raw/blobs/gh/0.txt */;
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
                     d = new String[6];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "\u00c2\u008d\u0085BT\u0000z\u00c8?\u00fc\u00a6\u00ef\u00ebj8\u000b\u0006'`\u00c9~.\u0095a";
                     int k = "\u00c2\u008d\u0085BT\u0000z\u00c8?\u00fc\u00a6\u00ef\u00ebj8\u000b\u0006'`\u00c9~.\u0095a".length();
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
                                    f = along;
                                    g = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0086\u0002\u00d6\u001e\u0082\u0087\u0086}\u0018\u0007\u00c9\u00fb4RbP";
                                 k = "\u0086\u0002\u00d6\u001e\u0082\u0087\u0086}\u0018\u0007\u00c9\u00fb4RbP".length();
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

                  s1 = "\u00ce#\u00e7\u00a0r\u000f\u00a6\u0085k\u00eeP\u00a8\\\u001dEZJ?\u0087\u00e5\f\u0018S\u0088 04\r\u001dsA.\u00faG\u001fL\u0013EY\u00db:\u0005q\u000e\u00ac\u00e1\u00d43\u00e7\"\u00eci\u009c~O\u00d0\u00c3";
                  l1 = "\u00ce#\u00e7\u00a0r\u000f\u00a6\u0085k\u00eeP\u00a8\\\u001dEZJ?\u0087\u00e5\f\u0018S\u0088 04\r\u001dsA.\u00faG\u001fL\u0013EY\u00db:\u0005q\u000e\u00ac\u00e1\u00d43\u00e7\"\u00eci\u009c~O\u00d0\u00c3"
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30610;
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
            throw new RuntimeException("su/catlean/gh", exception);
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
         throw new RuntimeException("su/catlean/gh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13153;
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
            throw new RuntimeException("su/catlean/gh", exception);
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
         throw new RuntimeException("su/catlean/gh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
