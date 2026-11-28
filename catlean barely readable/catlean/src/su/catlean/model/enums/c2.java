package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum c2 {
   public static final c2 FILL;
   public static final c2 OUTLINE;
   public static final c2 BOTH;
   private static String z;

   private c2() {
   }

   @NotNull
   public static EnumEntries K() {
      return i;
   }

   static {
      long i1 = xf.a(-8516970939758250725L, 5554082469882390010L, MethodHandles.lookup().lookupClass()).a(162884292966337L) ^ 115489467819907L;
      if (xm.a<"m">(-9204160063224315451L, i1) == null) {
         xm.a<"m">("NKbhV", -9134183065396366933L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int ix = 1; ix < 8; ix++) {
         abyte1[ix] = (byte)(i1 << ix * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "R\u00e4kt\u00b7\u00f8u\u00c9\b#\u008f\u00fa\u0095q\u009bb\u00bd\b\u00f31\u00fbl\u008e\u0007\u00d3B";
      int l = "R\u00e4kt\u00b7\u00f8u\u00c9\b#\u008f\u00fa\u0095q\u009bb\u00bd\b\u00f31\u00fbl\u008e\u0007\u00d3B".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            FILL = new c2();
            OUTLINE = new c2();
            BOTH = new c2();
            i = EnumEntriesKt.enumEntries(D);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void n(String var0) {
      z = var0;
   }

   public static String m() {
      return z;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }
}
