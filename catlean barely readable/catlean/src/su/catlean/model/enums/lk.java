package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum lk {
   public static final lk SWITCH;
   public static final lk TOGGLE;
   public static final lk EATING;
   private static final lk[] c;
   private static final EnumEntries z;

   private lk() {
   }

   @NotNull
   public static EnumEntries h() {
      return z;
   }

   private static final lk[] j() {
      return new lk[]{SWITCH, TOGGLE, EATING};
   }

   static {
      long i1 = xf.a(-3296024317931085451L, 912512509761724841L, MethodHandles.lookup().lookupClass()).a(225751520681731L) ^ 91686079429174L;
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
      String s = "B\t\u00d7=5)L\u0093\bF\u00d8\u00bc\u00bc)\u00ce\u00bf\u00fd\b\u00b1u\u00ad\b\u007f\u009e\u00fd\u008e";
      int l = "B\t\u00d7=5)L\u0093\bF\u00d8\u00bc\u00bc)\u00ce\u00bf\u00fd\b\u00b1u\u00ad\b\u007f\u009e\u00fd\u008e".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            SWITCH = new lk();
            TOGGLE = new lk();
            EATING = new lk();
            c = j();
            z = EnumEntriesKt.enumEntries(c);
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
