package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum m5 {
   public static final m5 DEFAULT;
   public static final m5 FULL;
   public static final m5 SEMI;
   private static final m5[] O;
   private static final EnumEntries G;

   private m5() {
   }

   @NotNull
   public static EnumEntries t() {
      return G;
   }

   private static final m5[] a() {
      return new m5[]{DEFAULT, FULL, SEMI};
   }

   static {
      long i1 = xf.a(-5051039676571606488L, 2208521396501662371L, MethodHandles.lookup().lookupClass()).a(14152225983708L) ^ 41736983578482L;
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
      String s = "\u00ea\u00fd\u00d2 {f\u0097\u0098\b\u00e8f\u009e\u0003\u00df\u008f\u0090u\b;D.?#\u00919f";
      int l = "\u00ea\u00fd\u00d2 {f\u0097\u0098\b\u00e8f\u009e\u0003\u00df\u008f\u0090u\b;D.?#\u00919f".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            DEFAULT = new m5();
            FULL = new m5();
            SEMI = new m5();
            O = a();
            G = EnumEntriesKt.enumEntries(O);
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
