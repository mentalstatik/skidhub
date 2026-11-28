package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ka {
   public static final ka OFF;
   public static final ka GRIM;
   public static final ka NCP_AIR;
   private static final ka[] X;
   private static final EnumEntries Y;

   private ka() {
   }

   @NotNull
   public static EnumEntries P() {
      return Y;
   }

   private static final ka[] Y() {
      return new ka[]{OFF, GRIM, NCP_AIR};
   }

   static {
      long i1 = xf.a(376825219683116994L, -4030116021489466683L, MethodHandles.lookup().lookupClass()).a(65292111769476L) ^ 58548617391146L;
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
      String s = "\u000e~x1\u0012\u00b5M\u00af\b\u00bc\u00a8\"\u00ca\u00e5\u009bC9\bW\u001e\u00b1\u0006\u0005\u0095\u00f9\u00c7";
      int l = "\u000e~x1\u0012\u00b5M\u00af\b\u00bc\u00a8\"\u00ca\u00e5\u009bC9\bW\u001e\u00b1\u0006\u0005\u0095\u00f9\u00c7".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            OFF = new ka();
            GRIM = new ka();
            NCP_AIR = new ka();
            X = Y();
            Y = EnumEntriesKt.enumEntries(X);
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
