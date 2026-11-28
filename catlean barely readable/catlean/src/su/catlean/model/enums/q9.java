package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum q9 {
   public static final q9 OFF;
   public static final q9 CHAT;
   public static final q9 NOTIFICATION;
   public static final q9 BOTH;
   private static final q9[] l;
   private static final EnumEntries k;

   private q9() {
   }

   @NotNull
   public static EnumEntries W() {
      return k;
   }

   private static final q9[] g() {
      return new q9[]{OFF, CHAT, NOTIFICATION, BOTH};
   }

   static {
      long lx = xf.a(6736811933237916721L, -4869211070370858101L, MethodHandles.lookup().lookupClass()).a(174700227262190L) ^ 90173403466454L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(lx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(lx << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = "\u0085\u009a\u00c8\u00bd}\u00b6I\u00a0\u00106\u007f| j+\u00e7D(\u009d\u0088\u0084s\u00f1\u00aa\b";
      int kx = "\u0085\u009a\u00c8\u00bd}\u00b6I\u00a0\u00106\u007f| j+\u00e7D(\u009d\u0088\u0084s\u00f1\u00aa\b".length();
      char c0 = '\b';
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
                  if ((i1 += c0) >= kx) {
                     OFF = new q9();
                     CHAT = new q9();
                     NOTIFICATION = new q9();
                     BOTH = new q9();
                     l = g();
                     k = EnumEntriesKt.enumEntries(l);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < kx) {
                     c0 = s.charAt(i1);
                     continue label28;
                  }

                  s = "\u0014Q\u00c8Cx\u00a4\u00015\b=tT\u00e4\u007fW\u00ba\u00df";
                  kx = "\u0014Q\u00c8Cx\u00a4\u00015\b=tT\u00e4\u007fW\u00ba\u00df".length();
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

      for (int kx = 0; kx < j; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }
}
