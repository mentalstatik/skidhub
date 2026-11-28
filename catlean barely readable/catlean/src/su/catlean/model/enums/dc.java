package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum dc {
   public static final dc OFF;
   public static final dc ALWAYS;
   public static final dc ONLY_SAFE;
   private static final dc[] a;
   private static final EnumEntries R;

   private dc() {
   }

   @NotNull
   public static EnumEntries G() {
      return R;
   }

   private static final dc[] R() {
      return new dc[]{OFF, ALWAYS, ONLY_SAFE};
   }

   static {
      long i1 = xf.a(7270072435127751445L, 1506883790469056033L, MethodHandles.lookup().lookupClass()).a(29144847490669L) ^ 92578418043872L;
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
      String s = "]\u00a0\u00b5\u00af\u000e\u00edZo\u0010cs\u00fe\u00d4\u00dfV\u00a3\u00b4{\u00c0V\u008e\u009e\u00c7\u00e7>\b\\\u00dc\u00acAj1\u00dfL";
      int l = "]\u00a0\u00b5\u00af\u000e\u00edZo\u0010cs\u00fe\u00d4\u00dfV\u00a3\u00b4{\u00c0V\u008e\u009e\u00c7\u00e7>\b\\\u00dc\u00acAj1\u00dfL".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            OFF = new dc();
            ALWAYS = new dc();
            ONLY_SAFE = new dc();
            a = R();
            R = EnumEntriesKt.enumEntries(a);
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
