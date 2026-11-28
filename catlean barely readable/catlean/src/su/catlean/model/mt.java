package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.net.su;

public final class mt {
   @NotNull
   public static final mt h;
   @NotNull
   private static final ArrayDeque n;
   @NotNull
   private static final ArrayDeque T;
   private static boolean G;
   private static int[] F;
   private static final long a = xf.a(5623722428224886734L, -3324822279614000522L, MethodHandles.lookup().lookupClass()).a(114713287500571L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private mt() {
   }

   @Flow(
      priority = 10
   )
   private final void s(PlayerUpdateEvent var1) {
      long i = a ^ 92695023464780L;
      long j = i ^ 27340503536669L;
      this.S(j, mt::c);
   }

   @Flow(
      priority = -10
   )
   private final void T(PlayerUpdateEvent var1) {
      long i = a ^ 45757532426423L;
      long j = i ^ 111112037414374L;
      this.S(j, mt::K);
   }

   @Flow
   private final void c(PostTasksProcessEvent var1) {
      long i = a ^ 60641929396080L;
      long j = i ^ 136016318601761L;
      this.S(j, mt::b);
   }

   public final void D(int param1, byte param2, boolean param3, @NotNull Runnable param4, long param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mt.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/mt.txt]
   public static void U(mt var0, int var1, byte var2, boolean var3, Runnable var4, int var5, long var6, Object var8) {
      var6 = a ^ var6;
      long i = var6 ^ 129400426431693L;
      String s = xm.a<"m">(3117416752627252629L, var6);

      int j;
      label61: {
         label60: {
            try {
               j = var5 & 1;
               if (s == null) {
                  break label61;
               }

               if (j == 0) {
                  break label60;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 3127797983626925408L, var6);
            }

            var1 = 0;
         }

         j = var5 & 2;
      }

      String s1;
      label52: {
         label51: {
            label50: {
               try {
                  s1 = s;
                  if (var6 < 0L) {
                     break label52;
                  }

                  if (s == null) {
                     break label51;
                  }

                  if (j == 0) {
                     break label50;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, 3127797983626925408L, var6);
               }

               var2 = b<"u">(30388, 1982702728703694777L ^ var6);
            }

            j = var5 & 4;
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3127797983626925408L, var6);
         }
      }

      label39: {
         label38: {
            try {
               if (s1 == null) {
                  break label38;
               }

               if (j == 0) {
                  break label39;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 3127797983626925408L, var6);
            }

            j = 1;
         }

         var3 = j;
      }

      var0.D(var1, (byte)var2, (boolean)var3, var4, i);
   }

   private final void S(long param1, Function1 param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mt.txt]
   }

   private static final boolean c(k2 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mt.txt]
   }

   private static final boolean K(k2 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mt.txt]
   }

   private static final boolean b(k2 var0) {
      long i = a ^ 137376572392454L;
      String s1 = xm.a<"m">(-2184478016102647943L, i);
      Intrinsics.checkNotNullParameter(var0, a<"r">(365, 6398043597911055392L ^ i));
      String s = s1;

      try {
         boolean flag = var0.K();
         if (s == null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2196545618758082676L, i);
      }

      return false;
   }

   static {
      long l1 = a ^ 95366491772848L;
      int[] aint = new int[4];
      xm.a<"m">(aint, 3632948580806732117L, l1);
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
      String s1 = "\u0099\u00dcY\u00feK\u00ce\u00b6^_AR\u00e3J6T# \u0012\u00f5\u00b23v\u00fd{\t\u00caK\u00940\u00b0i\u00a1\u00a7\u000fd\u0084\u00b6P\u009d=\u00b9\u0083ZT\u00fb\u009e\u0088\u00fb\u00d1";
      int k1 = "\u0099\u00dcY\u00feK\u00ce\u00b6^_AR\u00e3J6T# \u0012\u00f5\u00b23v\u00fd{\t\u00caK\u00940\u00b0i\u00a1\u00a7\u000fd\u0084\u00b6P\u009d=\u00b9\u0083ZT\u00fb\u009e\u0088\u00fb\u00d1"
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u0011\u00f0\u00e0\u00c48:\u009ce\u00b0r}\u0097\u00cd\u00bf\u00cdl\u0012v\u0082\u00f3+\f\u00c9h";
                     int k = "\u0011\u00f0\u00e0\u00c48:\u009ce\u00b0r}\u0097\u00cd\u00bf\u00cdl\u0012v\u0082\u00f3+\f\u00c9h".length();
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

                     e = along;
                     f = new Integer[3];
                     h = new mt();
                     n = new ArrayDeque();
                     T = new ArrayDeque();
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

                  s1 = "\u00f7\u00d57L\u0091\u00c7\u0011`=\u00ae\u0018\u00cdx\u00c0\u008b\u00a3\u0018P\u0082\u00a3\u00ce\u00e4ZU\u000e\u00a6PX\u00aa\u00ed\u0086\u0099JH=7h\u00d0\u00ec*\u0083";
                  k1 = "\u00f7\u00d57L\u0091\u00c7\u0011`=\u00ae\u0018\u00cdx\u00c0\u008b\u00a3\u0018P\u0082\u00a3\u00ce\u00e4ZU\u000e\u00a6PX\u00aa\u00ed\u0086\u0099JH=7h\u00d0\u00ec*\u0083"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
   }

   public static void A(int[] var0) {
      F = var0;
   }

   public static int[] G() {
      return F;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 15801;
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
            throw new RuntimeException("su/catlean/mt", exception);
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
         throw new RuntimeException("su/catlean/mt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2838;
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
            throw new RuntimeException("su/catlean/mt", exception);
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
         throw new RuntimeException("su/catlean/mt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
