package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.w;

public enum ll {
   public static final ll ALWAYS;
   public static final ll CONDITIONS;
   public static final ll OFF;
   private static final ll[] S;
   private static final EnumEntries w;

   private ll() {
   }

   @NotNull
   public static EnumEntries w() {
      return w;
   }

   private static final ll[] v() {
      return new ll[]{ALWAYS, CONDITIONS, OFF};
   }

   static {
      long i1 = xf.a(7813969879380096885L, 4330098954718908639L, MethodHandles.lookup().lookupClass()).a(201111029536259L) ^ 114400389146382L;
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
      String s = "aT@\u0086L\u0013m9\b\u0086\u00b7\u0099\u00e1\u00c1\u00af\u000e\u007f\u0010\u00aay\u0082\u00a1g4\u00a0p@w\u00c8\u00f7\u00cc,\u00dd\u00f0";
      int l = "aT@\u0086L\u0013m9\b\u0086\u00b7\u0099\u00e1\u00c1\u00af\u000e\u007f\u0010\u00aay\u0082\u00a1g4\u00a0p@w\u00c8\u00f7\u00cc,\u00dd\u00f0"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            ALWAYS = new ll();
            CONDITIONS = new ll();
            OFF = new ll();
            S = v();
            w = EnumEntriesKt.enumEntries(S);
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
