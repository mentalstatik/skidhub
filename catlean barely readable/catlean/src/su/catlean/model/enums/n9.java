package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum n9 {
   public static final n9 OFF;
   public static final n9 VULCAN;
   public static final n9 DEFAULT;
   private static final n9[] Q;
   private static final EnumEntries B;

   private n9() {
   }

   @NotNull
   public static EnumEntries U() {
      return B;
   }

   private static final n9[] S() {
      return new n9[]{OFF, VULCAN, DEFAULT};
   }

   static {
      long i1 = xf.a(395595797659340820L, -641908723084647449L, MethodHandles.lookup().lookupClass()).a(17391519812533L) ^ 138574683536958L;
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
      String s = "\r\u00d2\u00ee\r\u00ccj\u001e\u0090\b\u00aa\u001f\u00897`\u00ab\u00ac)\b0\u0015\u00af5^\u0019\u001e'";
      int l = "\r\u00d2\u00ee\r\u00ccj\u001e\u0090\b\u00aa\u001f\u00897`\u00ab\u00ac)\b0\u0015\u00af5^\u0019\u001e'".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            OFF = new n9();
            VULCAN = new n9();
            DEFAULT = new n9();
            Q = S();
            B = EnumEntriesKt.enumEntries(Q);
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
