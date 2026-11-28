package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum n1 {
   public static final n1 Off;
   public static final n1 Jitter;
   public static final n1 Glide;
   private static final n1[] R;
   private static final EnumEntries O;

   private n1() {
   }

   @NotNull
   public static EnumEntries c() {
      return O;
   }

   private static final n1[] E() {
      return new n1[]{Off, Jitter, Glide};
   }

   static {
      long i1 = xf.a(-4947740275752378901L, -147415645242748848L, MethodHandles.lookup().lookupClass()).a(13101333044570L) ^ 47198494573958L;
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
      String s = "\u0095\u00a3c\u00a9\u00df\u00bf\u00ed\u00ec\b\u007fP\u00e4\u00fb\u001aF\u009e\u00a3\b\u008bF\u00fb0g\u00b6F\u0017";
      int l = "\u0095\u00a3c\u00a9\u00df\u00bf\u00ed\u00ec\b\u007fP\u00e4\u00fb\u001aF\u009e\u00a3\b\u008bF\u00fb0g\u00b6F\u0017".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Off = new n1();
            Jitter = new n1();
            Glide = new n1();
            R = E();
            O = EnumEntriesKt.enumEntries(R);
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
