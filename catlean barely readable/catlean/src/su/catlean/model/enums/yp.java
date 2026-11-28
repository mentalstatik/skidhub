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
import org.jetbrains.annotations.NotNull;

public enum yp {
   public static final yp Fade;
   public static final yp Hover;
   public static final yp Decrease;
   public static final yp Static;
   public static final yp Flash;
   public static final yp Grow;
   public static final yp FILL;
   public static final yp TNT;
   public static final yp Pull;
   private static final long a = xf.a(-3425204832447305514L, -5992185724665991561L, MethodHandles.lookup().lookupClass()).a(158811270757071L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private yp() {
   }

   @NotNull
   public static EnumEntries y() {
      return G;
   }

   static {
      long l1 = a ^ 46177042765421L;
      long l3 = l1 ^ 135793127279320L;
      int i2 = (int)((l1 ^ 135793127279320L) >>> 32);
      int j2 = (int)((l1 ^ 135793127279320L) << 32 >>> 48);
      int k2 = (int)(l3 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j1 = 0;
      String s1 = "o\u0013l/a\u00a5\u00ea\u00dd\u009b]\u00dfL\u00eb0\u00afD\bII\u00c1\u009d\u00fa#9*\b\u00a9@\u0081=/\u009d\u00c3\u0081\b\u00a4f\u00a8\u00ca\u0093\b\u00dc\u00de\b\u00f0I!\u00e9\u0094b\u00bb|\b\u00b5c\u00bb\u00f0\u00ac\u00cb\u00cc\u00ca\b\u00b6\u008b\u00b3\u0018w\u00c1\b=";
      int k1 = "o\u0013l/a\u00a5\u00ea\u00dd\u009b]\u00dfL\u00eb0\u00afD\bII\u00c1\u009d\u00fa#9*\b\u00a9@\u0081=/\u009d\u00c3\u0081\b\u00a4f\u00a8\u00ca\u0093\b\u00dc\u00de\b\u00f0I!\u00e9\u0094b\u00bb|\b\u00b5c\u00bb\u00f0\u00ac\u00cb\u00cc\u00ca\b\u00b6\u008b\u00b3\u0018w\u00c1\b="
         .length();
      char c0 = 16;
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     d = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String s = "\u00d9\u00edE\u0092\u00ca\u00aabW\u0095\u0003,p\u00b5\u0083\u00e6\u00ba\u00f2\u00de/_\u00b4\u00ce\u00dah`B\u0011\\\u009du|]\u0011jZt\u00dd\u000f\u0084b";
                     int k = "\u00d9\u00edE\u0092\u00ca\u00aabW\u0095\u0003,p\u00b5\u0083\u00e6\u00ba\u00f2\u00de/_\u00b4\u00ce\u00dah`B\u0011\\\u009du|]\u0011jZt\u00dd\u000f\u0084b"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i3 = j++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i3] = k3;
                                 if (b0 >= k) {
                                    b = along;
                                    c = new Integer[7];
                                    Fade = new yp();
                                    Hover = new yp();
                                    Decrease = new yp();
                                    Static = new yp();
                                    Flash = new yp();
                                    Grow = new yp();
                                    FILL = new yp();
                                    TNT = new yp();
                                    Pull = new yp();
                                    G = EnumEntriesKt.enumEntries(O);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00d1p\u00bc&\u00b2\u00d1\u00e7\u00ec\u00ee\u00e9a\u009a\u00be*/\u00b5";
                                 k = "\u00d1p\u00bc&\u00b2\u00d1\u00e7\u00ec\u00ee\u00e9a\u009a\u00be*/\u00b5".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           j3 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "&\u00cca\u00cd\u00eb2\r\u00e7\b\u009c\u00bf\u00e3\u00d1^%\u0003\u0097";
                  k1 = "&\u00cca\u00cd\u00eb2\r\u00e7\b\u009c\u00bf\u00e3\u00d1^%\u0003\u0097".length();
                  c0 = '\b';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            b1 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 2766;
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
            throw new RuntimeException("su/catlean/yp", exception);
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
         throw new RuntimeException("su/catlean/yp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
