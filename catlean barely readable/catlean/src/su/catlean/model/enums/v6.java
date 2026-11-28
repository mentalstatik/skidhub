package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum v6 {
   public static final v6 NORMAL;
   public static final v6 ENCHANTED;
   private static final v6[] T;
   private static final EnumEntries r;

   private v6() {
   }

   @NotNull
   public static EnumEntries y() {
      return r;
   }

   private static final v6[] O() {
      return new v6[]{NORMAL, ENCHANTED};
   }

   static {
      long i1 = xf.a(3529482759999663578L, -6088991686333296493L, MethodHandles.lookup().lookupClass()).a(174421583734485L) ^ 67941094433501L;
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
      String s = "\u00ee\u00ce\u0091\u00fa\u00ba\u0018\u0007\u00e0\u0010\u000f\u00c4\u00f3\u00db\u00c2\u00cf\u0014ylh\u008b\u00fe\fz{@";
      int l = "\u00ee\u00ce\u0091\u00fa\u00ba\u0018\u0007\u00e0\u0010\u000f\u00c4\u00f3\u00db\u00c2\u00cf\u0014ylh\u008b\u00fe\fz{@".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NORMAL = new v6();
            ENCHANTED = new v6();
            T = O();
            r = EnumEntriesKt.enumEntries(T);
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
