package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum ya {
   public static final ya BREACH;
   public static final ya DENSITY;
   public static final ya ANY;
   public static final ya OFF;
   private static final ya[] T;
   private static final EnumEntries o;

   private ya() {
   }

   @NotNull
   public static EnumEntries V() {
      return o;
   }

   private static final ya[] k() {
      return new ya[]{BREACH, DENSITY, ANY, OFF};
   }

   static {
      long l = xf.a(-7368986911903639823L, -8352311409849303496L, MethodHandles.lookup().lookupClass()).a(267246601286570L) ^ 119649209222856L;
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
      String s = "\u00e2\u001b\u00f0\u000e\u00a3\u000eB\u001e\b\u00b9\u00ab\f\u008e.\u00ff4\u00fe";
      int k = "\u00e2\u001b\u00f0\u000e\u00a3\u000eB\u001e\b\u00b9\u00ab\f\u008e.\u00ff4\u00fe".length();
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
                     BREACH = new ya();
                     DENSITY = new ya();
                     ANY = new ya();
                     OFF = new ya();
                     T = k();
                     o = EnumEntriesKt.enumEntries(T);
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

                  s = "9\u00f4\bn4\u0094\u00e7\u0080\b\u009a\u00eaR\u00c3\u001b\u00b6H)";
                  k = "9\u00f4\bn4\u0094\u00e7\u0080\b\u009a\u00eaR\u00c3\u001b\u00b6H)".length();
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
