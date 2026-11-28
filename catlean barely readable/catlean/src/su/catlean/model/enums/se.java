package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum se {
   public static final se NONE;
   public static final se ONLY_LETHAL;
   public static final se FULL;
   private static final se[] O;
   private static final EnumEntries f;
   private static int[] Q;

   private se() {
   }

   @NotNull
   public static EnumEntries z() {
      return f;
   }

   private static final se[] W() {
      return new se[]{NONE, ONLY_LETHAL, FULL};
   }

   static {
      long i1 = xf.a(-8445115300110075800L, -6900227376151145540L, MethodHandles.lookup().lookupClass()).a(50573518449673L) ^ 17052624307586L;
      if (xm.a<"m">(-1836363687632348116L, i1) == null) {
         xm.a<"m">(new int[5], -1870396146616142552L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "\u00bb\u00054\u00df\u00ea\u0093T\u00a9\b\u00e7\u00e2<\u001b\u00ee1T\b\u0010\u00be\u0017\u0097\u00dbK\u00a2L\u008aqz8\u001f\u00fa\u00f8fZ";
      int l = "\u00bb\u00054\u00df\u00ea\u0093T\u00a9\b\u00e7\u00e2<\u001b\u00ee1T\b\u0010\u00be\u0017\u0097\u00dbK\u00a2L\u008aqz8\u001f\u00fa\u00f8fZ"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NONE = new se();
            ONLY_LETHAL = new se();
            FULL = new se();
            O = W();
            f = EnumEntriesKt.enumEntries(O);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void M(int[] var0) {
      Q = var0;
   }

   public static int[] Q() {
      return Q;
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
