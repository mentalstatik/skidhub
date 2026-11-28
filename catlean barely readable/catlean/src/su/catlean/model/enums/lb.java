package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum lb {
   public static final lb AUTO;
   public static final lb ALL;
   private static final lb[] y;
   private static final EnumEntries x;
   private static int B;

   private lb() {
   }

   @NotNull
   public static EnumEntries S() {
      return x;
   }

   private static final lb[] O() {
      return new lb[]{AUTO, ALL};
   }

   static {
      long i1 = xf.a(-2627270362777436699L, 4606739248343988203L, MethodHandles.lookup().lookupClass()).a(1683732698136L) ^ 67136158356249L;
      if (xm.a<"m">(-6384456648765233637L, i1) != 0) {
         xm.a<"m">(49, -6406985342761481667L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k = 0;
      String s = "\u00ed\u001c\\*0D\u00f5?\b%\u0018R\u00a52\u00b7\u0096J";
      int l = "\u00ed\u001c\\*0D\u00f5?\b%\u0018R\u00a52\u00b7\u0096J".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            AUTO = new lb();
            ALL = new lb();
            y = O();
            x = EnumEntriesKt.enumEntries(y);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void P(int var0) {
      B = var0;
   }

   public static int P() {
      return B;
   }

   public static int l() {
      int i = P();

      try {
         return i == 0 ? 74 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
