package su.catlean.model;

import java.awt.Color;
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
import su.catlean.config.ng;

public final class m1 {
   @NotNull
   private static ng A;
   private static final long a = xf.a(5911442534168217614L, -390477068005559286L, MethodHandles.lookup().lookupClass()).a(70367116673301L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final ng Y() {
      return A;
   }

   public static final void V(long var0, @NotNull ng var2) {
      var0 = a ^ var0;
      Intrinsics.checkNotNullParameter(var2, a<"b">(10103, 3267606841318658874L ^ var0));
      A = var2;
   }

   static {
      long i2 = a ^ 112757008101623L;
      long j2 = i2 ^ 94685579957833L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k1 = 0;
      String s1 = "&b\r[K\u00e4\u0095d\u00ee\u00f6\u00c4\u00d0\u00b2\u0001~N\u0010\u00d2]\u00e6\u00c6\u00b1\u00d2\u00c8L\u0015\u00d2\u00d2&\u00fd\u0080#}";
      int l1 = "&b\r[K\u00e4\u0095d\u00ee\u00f6\u00c4\u00d0\u00b2\u0001~N\u0010\u00d2]\u00e6\u00c6\u00b1\u00d2\u00c8L\u0015\u00d2\u00d2&\u00fd\u0080#}"
         .length();
      char c0 = 16;
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int i3 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            b = astring;
            c = new String[2];
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i2 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[29];
            int j = 0;
            String s = "<encrypted string table #1 — raw/blobs/m1/1.txt>";
            int k = 872 /* encrypted table #0, raw/blobs/m1/0.txt */;
            byte b0 = 0;

            label33:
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
                        (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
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
                           A = new ng(
                              a<"b">(3100, 4122048412333425687L ^ i2),
                              new Color((int)along[10]),
                              new Color((int)along[22]),
                              new Color((int)along[16], (int)along[4], (int)along[4]),
                              new Color((int)along[18], (int)along[19], (int)along[12]),
                              new Color((int)along[1], (int)along[8], (int)along[21]),
                              new Color((int)along[17], (int)along[3], (int)along[3]),
                              new Color((int)along[2], (int)along[11], (int)along[11]),
                              new Color((int)along[5], (int)along[25], (int)along[24]),
                              new Color((int)along[15], (int)along[14], (int)along[7], (int)along[6]),
                              new Color((int)along[13], (int)along[0], (int)along[23], (int)along[20]),
                              new Color((int)along[0], (int)along[0], (int)along[9], (int)along[28]),
                              j2,
                              new Color((int)along[26], (int)along[26], (int)along[27], (int)along[3])
                           );
                           return;
                        }
                        break;
                     default:
                        along1[i3] = l2;
                        if (b0 < k) {
                           continue label33;
                        }

                        s = "'\u00ddk\r\u009d\u00fe\u0018\u00f7\u00c22\u00cc\u0086\u001aW\u00c1\u00c2";
                        k = "'\u00ddk\r\u009d\u00fe\u0018\u00f7\u00c22\u00cc\u0086\u001aW\u00c1\u00c2".length();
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

         c0 = s1.charAt(j1);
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 12202;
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
            throw new RuntimeException("su/catlean/m1", exception);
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
         throw new RuntimeException("su/catlean/m1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
