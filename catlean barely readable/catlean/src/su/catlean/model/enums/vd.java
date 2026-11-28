package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum vd {
   public static final vd ABORT;
   public static final vd STOP;
   public static final vd NONE;
   private static final vd[] e;
   private static final EnumEntries n;

   private vd() {
   }

   @NotNull
   public static EnumEntries m() {
      return n;
   }

   private static final vd[] h() {
      return new vd[]{ABORT, STOP, NONE};
   }

   static {
      long i1 = xf.a(3921425856353951851L, -3718406210888005137L, MethodHandles.lookup().lookupClass()).a(242619476573946L) ^ 84566398430944L;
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
      String s = "\u00b6\u00b2\u00c5\u0010$Z\u009cX\b\u00d4\u00fcp\r\u00e1yRX\b\u00d5\u00c9\u00e9\u00f6\u00f0\u0019-r";
      int l = "\u00b6\u00b2\u00c5\u0010$Z\u009cX\b\u00d4\u00fcp\r\u00e1yRX\b\u00d5\u00c9\u00e9\u00f6\u00f0\u0019-r".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            ABORT = new vd();
            STOP = new vd();
            NONE = new vd();
            e = h();
            n = EnumEntriesKt.enumEntries(e);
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
