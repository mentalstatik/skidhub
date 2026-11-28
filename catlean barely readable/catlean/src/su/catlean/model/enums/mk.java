package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum mk {
   public static final mk NCP;
   public static final mk DEFAULT;
   public static final mk ANTI;
   private static final mk[] p;
   private static final EnumEntries b;
   private static String[] g;

   private mk() {
   }

   @NotNull
   public static EnumEntries R() {
      return b;
   }

   private static final mk[] A() {
      return new mk[]{NCP, DEFAULT, ANTI};
   }

   static {
      long i1 = xf.a(-6022768760689264865L, 1539755018748276726L, MethodHandles.lookup().lookupClass()).a(162502074201752L) ^ 70737465735936L;
      if (xm.a<"m">(-2824069094128564228L, i1) != null) {
         xm.a<"m">(new String[2], -2824274744762751008L, i1);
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
      String s = "\u00c6o\u00bd\\\u0086F\u00d7j\b\u00a3\u00f7\u00ea\u00b6y\u00bc\u0081\\\b[\u0002\u00ad\u00da<\u00b4LD";
      int l = "\u00c6o\u00bd\\\u0086F\u00d7j\b\u00a3\u00f7\u00ea\u00b6y\u00bc\u0081\\\b[\u0002\u00ad\u00da<\u00b4LD".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NCP = new mk();
            DEFAULT = new mk();
            ANTI = new mk();
            p = A();
            b = EnumEntriesKt.enumEntries(p);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void Q(String[] var0) {
      g = var0;
   }

   public static String[] M() {
      return g;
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
