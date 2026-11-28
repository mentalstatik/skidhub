package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum t2 {
   public static final t2 NONE;
   public static final t2 ALL;
   public static final t2 ONLY_CRYSTALS;
   private static boolean v;

   private t2() {
   }

   @NotNull
   public static EnumEntries I() {
      return a;
   }

   static {
      long i1 = xf.a(-2906259291559362738L, -8508298900001240808L, MethodHandles.lookup().lookupClass()).a(164230049701031L) ^ 70377706956462L;
      if (xm.a<"m">(-3962602078584357055L, i1)) {
         xm.a<"m">(true, -3925678878045757828L, i1);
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
      String s = "\u00cd.\u00cf\u00c5$dp\u0082\u0010\u00d5\u0001\u00ba\u00f2\u0099W\u00ce\u00df\u00cch\u00d8\u0010\u00e8\u00e7\u0086[\b\u00d4\u00da=\u00a6E\u00a6Lc";
      int l = "\u00cd.\u00cf\u00c5$dp\u0082\u0010\u00d5\u0001\u00ba\u00f2\u0099W\u00ce\u00df\u00cch\u00d8\u0010\u00e8\u00e7\u0086[\b\u00d4\u00da=\u00a6E\u00a6Lc"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NONE = new t2();
            ALL = new t2();
            ONLY_CRYSTALS = new t2();
            a = EnumEntriesKt.enumEntries(F);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void u(boolean var0) {
      v = var0;
   }

   public static boolean E() {
      return v;
   }

   public static boolean Y() {
      boolean flag = E();

      try {
         return !flag;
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
