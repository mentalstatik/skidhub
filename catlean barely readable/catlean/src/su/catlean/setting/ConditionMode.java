package su.catlean.setting;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ConditionMode {
   public static final ConditionMode DEFAULT;
   public static final ConditionMode ALWAYS;
   public static final ConditionMode BOOLS;
   private static String v;

   private ConditionMode() {
   }

   @NotNull
   public static EnumEntries w() {
      return G;
   }

   static {
      long i1 = xf.a(-3191723699035116215L, -4053926910669245050L, MethodHandles.lookup().lookupClass()).a(250409880330368L) ^ 128758350905146L;
      if (xm.a<"m">(-6031516227358680590L, i1) == null) {
         xm.a<"m">("lqsT1", -6040260751592860716L, i1);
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
      String s = "\u0001X\u00dd\u00cc\u00e8\u00f1m)\b\u00cch\u0011\u00e5[\u00ef\u00fe\u0099\b\u00f6\u000b\u00bbD\u00b8\u00a0\u00f7x";
      int l = "\u0001X\u00dd\u00cc\u00e8\u00f1m)\b\u00cch\u0011\u00e5[\u00ef\u00fe\u0099\b\u00f6\u000b\u00bbD\u00b8\u00a0\u00f7x".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            DEFAULT = new ConditionMode();
            ALWAYS = new ConditionMode();
            BOOLS = new ConditionMode();
            G = EnumEntriesKt.enumEntries(e);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void z(String var0) {
      v = var0;
   }

   public static String Q() {
      return v;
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
