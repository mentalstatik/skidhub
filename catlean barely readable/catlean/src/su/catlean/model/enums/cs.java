package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum cs {
   public static final cs DEFAULT;
   public static final cs AROUND_PLAYERS;
   private static final cs[] b;
   private static final EnumEntries k;

   private cs() {
   }

   @NotNull
   public static EnumEntries e() {
      return k;
   }

   private static final cs[] W() {
      return new cs[]{DEFAULT, AROUND_PLAYERS};
   }

   static {
      long i1 = xf.a(-77954795413430307L, 103528161594739541L, MethodHandles.lookup().lookupClass()).a(125802880101009L) ^ 51949731747209L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int kx = 0;
      String s = "\u00c5,\u0002(A\u0097\u0098\u00bf\u0010~w\u00c6g \u001a\u00d4\u00cf}\u00ac\u00e9\u000f$;\u0001\u00d6";
      int l = "\u00c5,\u0002(A\u0097\u0098\u00bf\u0010~w\u00c6g \u001a\u00d4\u00cf}\u00ac\u00e9\u000f$;\u0001\u00d6".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[kx++] = s1;
         if ((j += c0) >= l) {
            DEFAULT = new cs();
            AROUND_PLAYERS = new cs();
            b = W();
            k = EnumEntriesKt.enumEntries(b);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }
}
