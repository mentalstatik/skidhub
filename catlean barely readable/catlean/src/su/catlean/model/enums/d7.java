package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum d7 {
   public static final d7 NONE;
   public static final d7 RANDOM;
   public static final d7 ROAMING;
   public static final d7 SINE;
   public static final d7 DRUNK_SINE;
   private static final d7[] l;
   private static final EnumEntries n;

   private d7() {
   }

   @NotNull
   public static EnumEntries H() {
      return n;
   }

   private static final d7[] C() {
      return new d7[]{NONE, RANDOM, ROAMING, SINE, DRUNK_SINE};
   }

   static {
      long lx = xf.a(-8676185727212743036L, 7904038873788184364L, MethodHandles.lookup().lookupClass()).a(160739302854334L) ^ 122454734115600L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(lx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(lx << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "J\u00f0\u0083\u00b9g\u00fc\u00c0\u00ce\b.)\u00e3\u0080\u00e5\u00b2\u008f\u008c\bb/\u0007X L\bK";
      int k = "J\u00f0\u0083\u00b9g\u00fc\u00c0\u00ce\b.)\u00e3\u0080\u00e5\u00b2\u008f\u008c\bb/\u0007X L\bK".length();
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
                     NONE = new d7();
                     RANDOM = new d7();
                     ROAMING = new d7();
                     SINE = new d7();
                     DRUNK_SINE = new d7();
                     l = C();
                     n = EnumEntriesKt.enumEntries(l);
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

                  s = "\u00be\u0011\u00a2\"\t\u00c5\u0001\u00cb\u00f9\u00c2N\u00bb\\3\u00ed\u001a\bOi\u00ae\u00dbr\u0091\u0085\u00fe";
                  k = "\u00be\u0011\u00a2\"\t\u00c5\u0001\u00cb\u00f9\u00c2N\u00bb\\3\u00ed\u001a\bOi\u00ae\u00dbr\u0091\u0085\u00fe".length();
                  c0 = 16;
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
