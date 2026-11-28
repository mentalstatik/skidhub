package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum nd {
   public static final nd Config;
   public static final nd Window;
   private static String T;

   private nd() {
   }

   @NotNull
   public static EnumEntries l() {
      return p;
   }

   static {
      long i1 = xf.a(2289984765120208198L, 823293325257071301L, MethodHandles.lookup().lookupClass()).a(254687779978322L) ^ 17832894619324L;
      if (xm.a<"m">(-4616998813286628692L, i1) != null) {
         xm.a<"m">("I0OQu", -4627705112964911540L, i1);
      }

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
      String s = "\u008c\u00ed\u00ed\u00ef\u0004\u008b\u009bi\bc\u00ee\u00bfH\u00f3\u00c4\u00bf\u00e8";
      int l = "\u008c\u00ed\u00ed\u00ef\u0004\u008b\u009bi\bc\u00ee\u00bfH\u00f3\u00c4\u00bf\u00e8".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Config = new nd();
            Window = new nd();
            p = EnumEntriesKt.enumEntries(Z);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void S(String var0) {
      T = var0;
   }

   public static String s() {
      return T;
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
