package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public enum ub {
   public static final ub CENTER;
   public static final ub LEFT;
   private static final ub[] O;
   private static final EnumEntries c;
   private static Module[] b;

   private ub() {
   }

   @NotNull
   public static EnumEntries K() {
      return c;
   }

   private static final ub[] u() {
      return new ub[]{CENTER, LEFT};
   }

   static {
      long i1 = xf.a(-1489985529882346297L, -1908354067169356247L, MethodHandles.lookup().lookupClass()).a(180408389623036L) ^ 59325240867222L;
      if (xm.a<"m">(-9213395341044617117L, i1) != null) {
         xm.a<"m">(new Module[5], -9176500118044047066L, i1);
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
      String s = "\u009b\u00e3\u00bb\u0092\u00b5\u00dc\u009c\u00d6\b.Q\u00e7\u008e\u00bb\u008dv\u0015";
      int l = "\u009b\u00e3\u00bb\u0092\u00b5\u00dc\u009c\u00d6\b.Q\u00e7\u008e\u00bb\u008dv\u0015".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            CENTER = new ub();
            LEFT = new ub();
            O = u();
            c = EnumEntriesKt.enumEntries(O);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void d(Module[] var0) {
      b = var0;
   }

   public static Module[] w() {
      return b;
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
