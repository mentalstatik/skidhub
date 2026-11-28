package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum qz {
   public static final qz DEFAULT;
   public static final qz LINES;
   public static final qz DOTS;
   private static final qz[] h;
   private static final EnumEntries e;
   private static int E;

   private qz() {
   }

   @NotNull
   public static EnumEntries y() {
      return e;
   }

   private static final qz[] z() {
      return new qz[]{DEFAULT, LINES, DOTS};
   }

   static {
      long i1 = xf.a(-5691803940959473156L, 5044861768251651134L, MethodHandles.lookup().lookupClass()).a(30447084834519L) ^ 112884631229593L;
      if (xm.a<"m">(4725330635685992795L, i1) == 0) {
         xm.a<"m">(87, 4742869923401124725L, i1);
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
      String s = "j\u00fawg=\u00c7\ns\b\u00a2\u00a0sA\u00b9A;\u008b\b\u00c0\u0014o\f\u0097\u00a4\u00e5E";
      int l = "j\u00fawg=\u00c7\ns\b\u00a2\u00a0sA\u00b9A;\u008b\b\u00c0\u0014o\f\u0097\u00a4\u00e5E".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            DEFAULT = new qz();
            LINES = new qz();
            DOTS = new qz();
            h = z();
            e = EnumEntriesKt.enumEntries(h);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void R(int var0) {
      E = var0;
   }

   public static int n() {
      return E;
   }

   public static int T() {
      int i = n();

      try {
         return i == 0 ? 17 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
