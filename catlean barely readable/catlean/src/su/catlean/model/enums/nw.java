package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum nw {
   public static final nw BEFORE_RANDOM;
   public static final nw AFTER_RANDOM;
   private static final nw[] f;
   private static final EnumEntries x;

   private nw() {
   }

   @NotNull
   public static EnumEntries J() {
      return x;
   }

   private static final nw[] R() {
      return new nw[]{BEFORE_RANDOM, AFTER_RANDOM};
   }

   static {
      long i1 = xf.a(-4963848345445070753L, -1896133542916370684L, MethodHandles.lookup().lookupClass()).a(16995130826792L) ^ 80291130017385L;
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
      String s = "\u00b2\u00a7\u00e0\u0001%\u00d4\u0000\u00d3\u00b0,m=V\u001b \u00d7\u0010b\u008a\u008c\u00b0\u00d6\u00b0b\u00d7\u0017\u00e0\u00b7\u00c9q\u00d2i\u00fc";
      int l = "\u00b2\u00a7\u00e0\u0001%\u00d4\u0000\u00d3\u00b0,m=V\u001b \u00d7\u0010b\u008a\u008c\u00b0\u00d6\u00b0b\u00d7\u0017\u00e0\u00b7\u00c9q\u00d2i\u00fc"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            BEFORE_RANDOM = new nw();
            AFTER_RANDOM = new nw();
            f = R();
            x = EnumEntriesKt.enumEntries(f);
            return;
         }

         c0 = s.charAt(j);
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
