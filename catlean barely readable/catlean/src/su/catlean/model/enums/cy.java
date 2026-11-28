package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum cy {
   public static final cy REMOVE;
   public static final cy REPLACE;
   public static final cy OFF;
   private static final cy[] a;
   private static final EnumEntries Z;

   private cy() {
   }

   @NotNull
   public static EnumEntries f() {
      return Z;
   }

   private static final cy[] p() {
      return new cy[]{REMOVE, REPLACE, OFF};
   }

   static {
      long i1 = xf.a(-6319498062685937019L, 5353216429679980237L, MethodHandles.lookup().lookupClass()).a(230494193937273L) ^ 137928670614118L;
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
      String s = "]\u001c\u00b7,N\u0089\u0098\u0086\b\u009cW~\u00c2\u0001\n\u00f2\u00fd\bdh\u00c0 \u00d4\u00b0t\u00de";
      int l = "]\u001c\u00b7,N\u0089\u0098\u0086\b\u009cW~\u00c2\u0001\n\u00f2\u00fd\bdh\u00c0 \u00d4\u00b0t\u00de".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            REMOVE = new cy();
            REPLACE = new cy();
            OFF = new cy();
            a = p();
            Z = EnumEntriesKt.enumEntries(a);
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
