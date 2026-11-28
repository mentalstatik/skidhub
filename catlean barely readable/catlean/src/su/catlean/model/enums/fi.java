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

enum fi {
   public static final fi Default;
   public static final fi Bonk;
   public static final fi Rubber;
   public static final fi Akrien;
   public static final fi Flip;
   public static final fi Snap;
   public static final fi Hook;
   public static final fi Swipe;
   public static final fi Tap;
   public static final fi Inject;
   public static final fi Slap;
   private static final fi[] W;
   private static final EnumEntries C;
   private static final long a = xf.a(-5142644340082769214L, 5735879253436104443L, MethodHandles.lookup().lookupClass()).a(72353687590963L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private fi() {
   }

   @NotNull
   public static EnumEntries Q() {
      return C;
   }

   private static final fi[] V(long var0) {
      var0 = a ^ var0;
      fi[] afi = new fi[a<"n">(18280, 5026261306351306513L ^ var0)];
      afi[0] = Default;
      afi[1] = Bonk;
      afi[2] = Rubber;
      afi[3] = Akrien;
      afi[4] = Flip;
      afi[5] = Snap;
      afi[a<"n">(18758, 7972189711655389499L ^ var0)] = Hook;
      afi[a<"n">(4851, 1714950645972341384L ^ var0)] = Swipe;
      afi[a<"n">(26150, 5289882401182049884L ^ var0)] = Tap;
      afi[a<"n">(23179, 443213694500690684L ^ var0)] = Inject;
      afi[a<"n">(32160, 2545090204282944988L ^ var0)] = Slap;
      return afi;
   }

   static {
      long l1 = a ^ 53618806273835L;
      long i2 = l1 ^ 16051015206041L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j1 = 0;
      String s1 = "\u009d\u00db\u0091\u00d7^\u000b\\\u00bc\b\u00a2\u00dcp\u0006\u00b7\u00e8TI\b\u00ac \u00e8\u00e6\u00dda\u00af\u0084\b\u00f5\u00ad\u00d9\u00f1\u00cc\u00e4\u00f1\u0092\b\u0016F\u00ab[\u00aeJ\u00a5\u001c\b\u00d4g\b\u009a\u0099\u00f2\tV\b(\u0006`\u00a9\u008a*\u00dc\u0088\b\u0007\u00ba\u00c9\u00b3\u00fc!\u00e4\u00ed\b\u00f6\u0017c+>\u00bd<\u00f8";
      int k1 = "\u009d\u00db\u0091\u00d7^\u000b\\\u00bc\b\u00a2\u00dcp\u0006\u00b7\u00e8TI\b\u00ac \u00e8\u00e6\u00dda\u00af\u0084\b\u00f5\u00ad\u00d9\u00f1\u00cc\u00e4\u00f1\u0092\b\u0016F\u00ab[\u00aeJ\u00a5\u001c\b\u00d4g\b\u009a\u0099\u00f2\tV\b(\u0006`\u00a9\u008a*\u00dc\u0088\b\u0007\u00ba\u00c9\u00b3\u00fc!\u00e4\u00ed\b\u00f6\u0017c+>\u00bd<\u00f8"
         .length();
      char c0 = '\b';
      int j2 = -1;

      label54:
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
                     long[] along = new long[11];
                     int j = 0;
                     String s = "\u0015\u00de]hKp\u00c7\u001f\u00df\u00a8\u00c1\u0086\u00f5]\u0015\u00f5KY\u00b41,\u00fa%1\u0089\u00ddQ\u0098| \u00e0\u001e\u00dfs{\u001fJ\u00de8\u00fd99\u00de\u00a7K<\u00b6\u00f2rh\u00a3\u001d\"\u00bdg\u0019\u0092\u00bbh\u00f7f\u001b/w\u00e8doy#\u00e4W\u00fc";
                     int k = "\u0015\u00de]hKp\u00c7\u001f\u00df\u00a8\u00c1\u0086\u00f5]\u0015\u00f5KY\u00b41,\u00fa%1\u0089\u00ddQ\u0098| \u00e0\u001e\u00dfs{\u001fJ\u00de8\u00fd99\u00de\u00a7K<\u00b6\u00f2rh\u00a3\u001d\"\u00bdg\u0019\u0092\u00bbh\u00f7f\u001b/w\u00e8doy#\u00e4W\u00fc"
                        .length();
                     byte b0 = 0;

                     label36:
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
                                    c = new Integer[11];
                                    Default = new fi();
                                    Bonk = new fi();
                                    Rubber = new fi();
                                    Akrien = new fi();
                                    Flip = new fi();
                                    Snap = new fi();
                                    Hook = new fi();
                                    Swipe = new fi();
                                    Tap = new fi();
                                    Inject = new fi();
                                    Slap = new fi();
                                    W = V(i2);
                                    C = EnumEntriesKt.enumEntries(W);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "6\u00e5\u009d\u009f\u00f6\u00aaz\fv\u00d5#\u00c4\u00f2\u00aa\u00d59";
                                 k = "6\u00e5\u009d\u009f\u00f6\u00aaz\fv\u00d5#\u00c4\u00f2\u00aa\u00d59".length();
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
                     continue label54;
                  }

                  s1 = "\u00be\u0018\u00b7\u009cQy\u0014\u00fc\b\u0096s\u009e\u00e7\u00e1\u00eaN\u00fc";
                  k1 = "\u00be\u0018\u00b7\u009cQy\u0014\u00fc\b\u0096s\u009e\u00e7\u00e1\u00eaN\u00fc".length();
                  c0 = '\b';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 29644;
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
            throw new RuntimeException("su/catlean/fi", exception);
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
         throw new RuntimeException("su/catlean/fi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
