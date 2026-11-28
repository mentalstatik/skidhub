package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum k {
   public static final k PAUSE;
   public static final k IGNORE;
   public static final k UNPRESS;
   public static final k LEGIT;
   private static final k[] a;
   private static final EnumEntries O;

   private k() {
   }

   @NotNull
   public static EnumEntries d() {
      return O;
   }

   private static final k[] K() {
      return new k[]{PAUSE, IGNORE, UNPRESS, LEGIT};
   }

   static {
      long l = xf.a(-6101021235051808468L, 307362626101464647L, MethodHandles.lookup().lookupClass()).a(226482653045560L) ^ 59825394854846L;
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
      String s = "\u00e6\u0011\u00f5B\u000b\u0089\u00de\u0007\b\u0004\u00f1\u00f5E\u008d\u008f/\u00bf";
      int k = "\u00e6\u0011\u00f5B\u000b\u0089\u00de\u0007\b\u0004\u00f1\u00f5E\u008d\u008f/\u00bf".length();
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
                  if ((i1 += c0) >= k) {
                     PAUSE = new k();
                     IGNORE = new k();
                     UNPRESS = new k();
                     LEGIT = new k();
                     a = K();
                     O = EnumEntriesKt.enumEntries(a);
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

                  s = "\u00da\u00e1FU\u0081\u00e1\u00ebO\b\u0084\u00ab\u00c4{\u0089\u00b91^";
                  k = "\u00da\u00e1FU\u0081\u00e1\u00ebO\b\u0084\u00ab\u00c4{\u0089\u00b91^".length();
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
