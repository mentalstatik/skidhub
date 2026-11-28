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
import su.catlean.module.Module;

public enum gx {
   public static final gx FadeOut;
   public static final gx Size;
   public static final gx Otkisuli;
   public static final gx Insert;
   public static final gx Fall;
   public static final gx Rocket;
   public static final gx Roll;
   public static final gx Off;
   private static final gx[] w;
   private static final EnumEntries F;
   private static Module[] L;
   private static final long a = xf.a(2128448510378747137L, 780748581126297144L, MethodHandles.lookup().lookupClass()).a(20846534913545L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private gx() {
   }

   @NotNull
   public static EnumEntries c() {
      return F;
   }

   private static final gx[] u(long var0) {
      var0 = a ^ var0;
      gx[] agx = new gx[a<"r">(7143, 2191101571147955881L ^ var0)];
      agx[0] = FadeOut;
      agx[1] = Size;
      agx[2] = Otkisuli;
      agx[3] = Insert;
      agx[4] = Fall;
      agx[5] = Rocket;
      agx[a<"r">(7221, 6204252776475523453L ^ var0)] = Roll;
      agx[a<"r">(9429, 7374847889853333916L ^ var0)] = Off;
      return agx;
   }

   static {
      long l1 = a ^ 12358373300149L;
      long i2 = l1 ^ 61427359441778L;
      if (xm.a<"m">(-1025770328895232299L, l1) == null) {
         xm.a<"m">(new Module[1], -1027939291882303564L, l1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "\u0080%t)$J\u00c8\u009f\b\u0012\u00fc\u00146\u00c6\u00f6\r\u00c8\bdo\u00a7\b\u008dAG\u00e6\b\u0088\u00fb\u0089\u007f\u007f\u0003`\u00bf\u0010gxb0\u00ac\u00c0\u00d7w+{\u00f4n\u00feZ\u00b9\u00d1\b\u00eb\u000b\u00f2&\u00c0\u00d6#\u00d0";
      int k1 = "\u0080%t)$J\u00c8\u009f\b\u0012\u00fc\u00146\u00c6\u00f6\r\u00c8\bdo\u00a7\b\u008dAG\u00e6\b\u0088\u00fb\u0089\u007f\u007f\u0003`\u00bf\u0010gxb0\u00ac\u00c0\u00d7w+{\u00f4n\u00feZ\u00b9\u00d1\b\u00eb\u000b\u00f2&\u00c0\u00d6#\u00d0"
         .length();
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
                     long[] along = new long[5];
                     int j = 0;
                     String s = "$\u00a3\u00e6H\u008c\u00c4/\u00e0\u00d4@\u00d58\u0003\u0096m\u00ee\u00b5\u00da\u008a\u0014\u00c2\u00da*\u00db";
                     int k = "$\u00a3\u00e6H\u008c\u00c4/\u00e0\u00d4@\u00d58\u0003\u0096m\u00ee\u00b5\u00da\u008a\u0014\u00c2\u00da*\u00db".length();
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
                                    c = new Integer[5];
                                    FadeOut = new gx();
                                    Size = new gx();
                                    Otkisuli = new gx();
                                    Insert = new gx();
                                    Fall = new gx();
                                    Rocket = new gx();
                                    Roll = new gx();
                                    Off = new gx();
                                    w = u(i2);
                                    F = EnumEntriesKt.enumEntries(w);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label40;
                                 }

                                 s = "\u008f\u0018\u00b6\u00c9,UYm\u00a8s\u00d4\u0080\u0096),\u0000";
                                 k = "\u008f\u0018\u00b6\u00c9,UYm\u00a8s\u00d4\u0080\u0096),\u0000".length();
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

                  s1 = "\u00c2p?Y(\u00a2\u00a3o\b\u0012\u001el\u001f\u0016\u00efY3";
                  k1 = "\u00c2p?Y(\u00a2\u00a3o\b\u0012\u001el\u001f\u0016\u00efY3".length();
                  c0 = '\b';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   public static void H(Module[] var0) {
      L = var0;
   }

   public static Module[] o() {
      return L;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 20877;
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
            throw new RuntimeException("su/catlean/gx", exception);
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
         throw new RuntimeException("su/catlean/gx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
