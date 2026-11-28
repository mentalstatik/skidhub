package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum y {
   public static final y REPEAT;
   public static final y OFF;
   public static final y NONE;
   private static final y[] Z;
   private static final EnumEntries y;
   private static String R;

   private y() {
   }

   @NotNull
   public static EnumEntries g() {
      return y;
   }

   private static final y[] P() {
      return new y[]{REPEAT, OFF, NONE};
   }

   static {
      long i1 = xf.a(-5974339991490695064L, -1933880233713697020L, MethodHandles.lookup().lookupClass()).a(118017601243323L) ^ 16263267751092L;
      if (xm.a<"m">(-4554316918884143775L, i1) != null) {
         xm.a<"m">("yPDU1", -4545670761286131222L, i1);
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
      String s = "Nq\u00ac\bHx\u00bc\u00cc\b\u0093\u00bf\u00f8\u0002\u0080\u0003\u00d0\u008e\b\u0005}\u00cc\u0004\u008fR.E";
      int l = "Nq\u00ac\bHx\u00bc\u00cc\b\u0093\u00bf\u00f8\u0002\u0080\u0003\u00d0\u008e\b\u0005}\u00cc\u0004\u008fR.E".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            REPEAT = new y();
            OFF = new y();
            NONE = new y();
            Z = P();
            y = EnumEntriesKt.enumEntries(Z);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void c(String var0) {
      R = var0;
   }

   public static String e() {
      return R;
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
