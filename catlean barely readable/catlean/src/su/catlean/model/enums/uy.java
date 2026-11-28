package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum uy {
   public static final uy Vanilla;
   public static final uy Creative;
   public static final uy MATRIX_JUMP;
   public static final uy GRIM_GLIDE;
   private static final uy[] q;
   private static final EnumEntries x;

   private uy() {
   }

   @NotNull
   public static EnumEntries S() {
      return x;
   }

   private static final uy[] R() {
      return new uy[]{Vanilla, Creative, MATRIX_JUMP, GRIM_GLIDE};
   }

   static {
      long l = xf.a(3600030713878106391L, 8933825624687800577L, MethodHandles.lookup().lookupClass()).a(32524880426121L) ^ 136700997174255L;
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
      String s = "\u00e0\u001c|a\u009a2\u00bbNE\u0092\u001bx:\u0006\u00d7!\b\u00cc?}68@MA";
      int k = "\u00e0\u001c|a\u009a2\u00bbNE\u0092\u001bx:\u0006\u00d7!\b\u00cc?}68@MA".length();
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
                     Vanilla = new uy();
                     Creative = new uy();
                     MATRIX_JUMP = new uy();
                     GRIM_GLIDE = new uy();
                     q = R();
                     x = EnumEntriesKt.enumEntries(q);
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

                  s = "\u0082\u00e8\u00f2Mg\u00ad\u0016\u00eb\u0010\u008a\u00fa\u00ce\u008f~\u0094;\u0010\u009bL\u00a2\u00fb\u00ba`->;\u00b8\u007f\u00d0\u00b2\u00c5\u00a2\u00e7";
                  k = "\u0082\u00e8\u00f2Mg\u00ad\u0016\u00eb\u0010\u008a\u00fa\u00ce\u008f~\u0094;\u0010\u009bL\u00a2\u00fb\u00ba`->;\u00b8\u007f\u00d0\u00b2\u00c5\u00a2\u00e7"
                     .length();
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
