package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum lw {
   public static final lw DROP;
   public static final lw FLY;
   public static final lw FALLING_STARS;
   public static final lw RAIN;
   private static final lw[] f;
   private static final EnumEntries z;

   private lw() {
   }

   @NotNull
   public static EnumEntries J() {
      return z;
   }

   private static final lw[] t() {
      return new lw[]{DROP, FLY, FALLING_STARS, RAIN};
   }

   static {
      long l = xf.a(8355717304886360546L, 124275062512248555L, MethodHandles.lookup().lookupClass()).a(120657100698500L) ^ 33928910117505L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = "\u0006i\u008a\u00f3~\u0082o\u00bb\u00dcM\u00a0\u008dQjP\u0086\b\u0091\u00e2$%S&`\u00d4";
      int k = "\u0006i\u008a\u00f3~\u0082o\u00bb\u00dcM\u00a0\u008dQjP\u0086\b\u0091\u00e2$%S&`\u00d4".length();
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
                     DROP = new lw();
                     FLY = new lw();
                     FALLING_STARS = new lw();
                     RAIN = new lw();
                     f = t();
                     z = EnumEntriesKt.enumEntries(f);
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

                  s = "\u00e8\u008c\u0092\u009e\u0014\u00b3\u000f\u0087\b\u00cd\u001b\u00f1\u00e5\u0097\u0086O\u0000";
                  k = "\u00e8\u008c\u0092\u009e\u0014\u00b3\u000f\u0087\b\u00cd\u001b\u00f1\u00e5\u0097\u0086O\u0000".length();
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
