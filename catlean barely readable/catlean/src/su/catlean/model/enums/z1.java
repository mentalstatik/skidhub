package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum z1 {
   public static final z1 Number;
   public static final z1 Hearts;
   public static final z1 Dots;
   private static final z1[] I;
   private static final EnumEntries r;

   private z1() {
   }

   @NotNull
   public static EnumEntries C() {
      return r;
   }

   private static final z1[] o() {
      return new z1[]{Number, Hearts, Dots};
   }

   static {
      long i1 = xf.a(7521954313346419300L, -5765751064614953899L, MethodHandles.lookup().lookupClass()).a(272659969849679L) ^ 11261222698761L;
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
      String s = "\u00bf\u009ebu\u008b\u00aa\u001f3\b\u00a6\u00e74I\u00d9E\u00d7^\b\u00f0\u0011\u00d46%\u0002=\u00ad";
      int l = "\u00bf\u009ebu\u008b\u00aa\u001f3\b\u00a6\u00e74I\u00d9E\u00d7^\b\u00f0\u0011\u00d46%\u0002=\u00ad".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Number = new z1();
            Hearts = new z1();
            Dots = new z1();
            I = o();
            r = EnumEntriesKt.enumEntries(I);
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
