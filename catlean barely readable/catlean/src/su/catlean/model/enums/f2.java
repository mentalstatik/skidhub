package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum f2 {
   public static final f2 HANDSHAKE;
   public static final f2 FRAME;
   public static final f2 CLOSE;
   public static final f2 PING;
   public static final f2 PONG;

   private f2() {
   }

   @NotNull
   public static EnumEntries g() {
      return u;
   }

   static {
      long l = xf.a(9212724644604347589L, 3547079720483713453L, MethodHandles.lookup().lookupClass()).a(146097961707617L) ^ 89424594226421L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "zn\u008d\u00bb\u00db.\u00a0\u0005\u008c\u00b7}\u00e9\u0002\u00e9\u00c3\u008f\b\u00d6\u00163\u009c\u00f2\u00b6\u009a\u00e6\b\u00d1\u00f9\u0084?\u00c01w\u00b3";
      int k = "zn\u008d\u00bb\u00db.\u00a0\u0005\u008c\u00b7}\u00e9\u0002\u00e9\u00c3\u008f\b\u00d6\u00163\u009c\u00f2\u00b6\u009a\u00e6\b\u00d1\u00f9\u0084?\u00c01w\u00b3"
         .length();
      char c0 = 16;
      int i1 = -1;

      label28:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     HANDSHAKE = new f2();
                     FRAME = new f2();
                     CLOSE = new f2();
                     PING = new f2();
                     PONG = new f2();
                     u = EnumEntriesKt.enumEntries(b);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label28;
                  }

                  s = "R}.\u00d2\u001c\u0013\u0012\u00cb\b\u00bb\u00a6LqN\u00f2&\"";
                  k = "R}.\u00d2\u001c\u0013\u0012\u00cb\b\u00bb\u00a6LqN\u00f2&\"".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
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
}
