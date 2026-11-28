package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class k5 {
   private static final long a = xf.a(-2728161281802393297L, -1136488810505660387L, MethodHandles.lookup().lookupClass()).a(60029598896892L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   @Nullable
   public static final wv l(long param0, @NotNull gr param2, @NotNull List param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k5.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/k5.txt]
   private static final boolean Y(float var0, long var1, float var3, gr var4) {
      var1 = a ^ var1;
      long i = var1 ^ 76673671731485L;
      int[] aint = xm.a<"m">(-1244151566650679658L, var1);

      label138: {
         try {
            boolean flag = var4.m();
            if (aint == null) {
               return flag;
            }

            if (flag) {
               break label138;
            }
         } catch (NoSuchElementException nosuchelementexception7) {
            throw xm.a<"m">(nosuchelementexception7, -1248896925587699029L, var1);
         }

         return false;
      }

      float f = var4.r().getHealth() + var4.r().getAbsorptionAmount();
      float f1 = lz.l(i).getHealth() + lz.l(i).getAbsorptionAmount();

      int l;
      label112: {
         label111: {
            try {
               float f2;
               l = (f2 = var0 * var4.V() - f) == 0.0F ? 0 : (f2 < 0.0F ? -1 : 1);
               if (aint == null) {
                  break label112;
               }

               if (l > 0) {
                  break label111;
               }
            } catch (NoSuchElementException nosuchelementexception6) {
               throw xm.a<"m">(nosuchelementexception6, -1248896925587699029L, var1);
            }

            l = 0;
            break label112;
         }

         l = 1;
      }

      int j = l;

      label102: {
         label101: {
            try {
               float f3;
               l = (f3 = var3 - f1) == 0.0F ? 0 : (f3 < 0.0F ? -1 : 1);
               if (aint == null) {
                  break label102;
               }

               if (l < 0) {
                  break label101;
               }
            } catch (NoSuchElementException nosuchelementexception5) {
               throw xm.a<"m">(nosuchelementexception5, -1248896925587699029L, var1);
            }

            l = 0;
            break label102;
         }

         l = 1;
      }

      int k = l;

      int[] aint1;
      label89: {
         label88: {
            try {
               float f4;
               l = (f4 = var3 - var4.t()) == 0.0F ? 0 : (f4 < 0.0F ? -1 : 1);
               aint1 = aint;
               if (var1 <= 0L) {
                  break label89;
               }

               if (aint == null) {
                  break label88;
               }

               if (l <= 0) {
                  return (boolean)0;
               }
            } catch (NoSuchElementException nosuchelementexception4) {
               throw xm.a<"m">(nosuchelementexception4, -1248896925587699029L, var1);
            }

            l = j;
         }

         try {
            aint1 = aint;
         } catch (NoSuchElementException nosuchelementexception1) {
            throw xm.a<"m">(nosuchelementexception1, -1248896925587699029L, var1);
         }
      }

      label79: {
         label78: {
            try {
               if (var1 < 0L) {
                  break label79;
               }

               if (aint1 == null) {
                  break label78;
               }

               if (l == 0) {
                  return (boolean)0;
               }
            } catch (NoSuchElementException nosuchelementexception3) {
               throw xm.a<"m">(nosuchelementexception3, -1248896925587699029L, var1);
            }

            l = k;
         }

         try {
            aint1 = aint;
         } catch (NoSuchElementException nosuchelementexception) {
            throw xm.a<"m">(nosuchelementexception, -1248896925587699029L, var1);
         }
      }

      try {
         if (aint1 == null) {
            return (boolean)l;
         }

         if (l != 0) {
            return (boolean)1;
         }
      } catch (NoSuchElementException nosuchelementexception2) {
         throw xm.a<"m">(nosuchelementexception2, -1248896925587699029L, var1);
      }

      return (boolean)0;
   }

   private static final boolean z(long param0, float param2, gr param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k5.txt]
   }

   @Nullable
   public static final kn d(@NotNull Blink param0, @NotNull BlockPos param1, long param2, @NotNull gr param4, boolean param5, boolean param6, boolean param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k5.txt]
   }

   private static final boolean x(float param0, float param1, boolean param2, long param3, gr param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k5.txt]
   }

   static {
      long k = a ^ 135313954990910L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int i1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/k5/1.txt>";
      int j1 = 1222 /* encrypted table #0, raw/blobs/k5/0.txt */;
      char c0 = 24;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[9];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -4099996113651210445L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "L)Dc\u0089\u00eb\u00afe\u0084\u00d3j\u00a2o\u000f\u0083\u00b9\u00f5\u00c1K\u00dd\u00ba\u00954\u00da&\u0013d>\u00a1\u00acV\u0084\u0010L\u000b\u00e3\u0001\u00b5\u009b0 \u0019K\u00fbu\u00b0\b\u00fa\u00db";
                  j1 = "L)Dc\u0089\u00eb\u00afe\u0084\u00d3j\u00a2o\u000f\u0083\u00b9\u00f5\u00c1K\u00dd\u00ba\u00954\u00da&\u0013d>\u00a1\u00acV\u0084\u0010L\u000b\u00e3\u0001\u00b5\u009b0 \u0019K\u00fbu\u00b0\b\u00fa\u00db"
                     .length();
                  c0 = ' ';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30056;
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
            throw new RuntimeException("su/catlean/k5", exception);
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
         throw new RuntimeException("su/catlean/k5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
