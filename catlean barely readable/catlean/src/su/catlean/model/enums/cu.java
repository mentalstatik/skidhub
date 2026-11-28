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

enum cu {
   public static final cu GAPPLE_SHIELD;
   public static final cu BALL_SHIELD;
   public static final cu GAPPLE_BALL;
   public static final cu BALL_TOTEM;
   public static final cu TOTEM_TOTEM;
   public static final cu BALL_BALL;
   public static final cu CUSTOM;
   private static final cu[] h;
   private static final EnumEntries j;
   private static final long a = xf.a(-3734305700929440978L, 4544819803221791642L, MethodHandles.lookup().lookupClass()).a(191413435785278L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private cu() {
   }

   @NotNull
   public static EnumEntries L() {
      return j;
   }

   private static final cu[] J(long var0) {
      var0 = a ^ var0;
      cu[] acu = new cu[a<"z">(6186, 7114943389937135967L ^ var0)];
      acu[0] = GAPPLE_SHIELD;
      acu[1] = BALL_SHIELD;
      acu[2] = GAPPLE_BALL;
      acu[3] = BALL_TOTEM;
      acu[4] = TOTEM_TOTEM;
      acu[5] = BALL_BALL;
      acu[a<"z">(1617, 3813929858452877095L ^ var0)] = CUSTOM;
      return acu;
   }

   static {
      long l1 = a ^ 4304761806408L;
      long i2 = l1 ^ 25737512509456L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "\u0089\u00a5*O/B\fZ\u009b\u0016\u00ee\u00d5:36\u00b6\b(\u00d1\u00bb\u00f4\u001eu\u00c3\t\u0010\u00b4\u00eb\u00e3!\u00e63}\u00bc\u0014o\u001a$|YD\u0083\u0010\u00a5\u00c9\u001d\u0082\u00ff\u001c\u00ed\u0082N\u00cb\u008d\u00aa\u0090\u00a2\u00e3_\u0010\u00f6\u0005\u009a\u00df\u0083\u00ads\u0094\u008d\u00ba\u00d5G\u0014\u00e9\u0086\u00b0";
      int k1 = "\u0089\u00a5*O/B\fZ\u009b\u0016\u00ee\u00d5:36\u00b6\b(\u00d1\u00bb\u00f4\u001eu\u00c3\t\u0010\u00b4\u00eb\u00e3!\u00e63}\u00bc\u0014o\u001a$|YD\u0083\u0010\u00a5\u00c9\u001d\u0082\u00ff\u001c\u00ed\u0082N\u00cb\u008d\u00aa\u0090\u00a2\u00e3_\u0010\u00f6\u0005\u009a\u00df\u0083\u00ads\u0094\u008d\u00ba\u00d5G\u0014\u00e9\u0086\u00b0"
         .length();
      char c0 = 16;
      int j2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int k2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (k2) {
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
                     long[] along = new long[3];
                     int jx = 0;
                     String s = "_\u00d8\u00ad\u0002\u001c\u00dd\u0095\u00b2\u00e1\u00db\u00b8d\u0095\u009e&\u0080\u0002\u00b2y\u001fyp\"\u00cc";
                     int k = "_\u00d8\u00ad\u0002\u001c\u00dd\u0095\u00b2\u00e1\u00db\u00b8d\u0095\u009e&\u0080\u0002\u00b2y\u001fyp\"\u00cc".length();
                     byte b0 = 0;

                     do {
                        k2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k2, b0).getBytes("ISO-8859-1");
                        k2 = jx++;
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
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[k2] = l2;
                     } while (b0 < k);

                     b = along;
                     c = new Integer[3];
                     GAPPLE_SHIELD = new cu();
                     BALL_SHIELD = new cu();
                     GAPPLE_BALL = new cu();
                     BALL_TOTEM = new cu();
                     TOTEM_TOTEM = new cu();
                     BALL_BALL = new cu();
                     CUSTOM = new cu();
                     h = J(i2);
                     j = EnumEntriesKt.enumEntries(h);
                     return;
                  }

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label45;
                  }

                  s1 = "\u00b2\u00efY;\u00df\u00d1\u00b9\u00ec\u0090z\u00a4\u00f5'\u00f8uX\u0010$,\u00f1\u00a52\u001b\u001c:\u00dc%\u0017\u0005b\u00bb\u0003\u009a";
                  k1 = "\u00b2\u00efY;\u00df\u00d1\u00b9\u00ec\u0090z\u00a4\u00f5'\u00f8uX\u0010$,\u00f1\u00a52\u001b\u001c:\u00dc%\u0017\u0005b\u00bb\u0003\u009a"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
         }
      }
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22319;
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
         long jx = b[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/cu", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[i] = k;
      }

      return c[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = a(i, jx);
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
         throw new RuntimeException("su/catlean/cu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
