package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum kz {
   public static final kz CUSTOM;
   public static final kz SYNC;
   public static final kz RGB;
   public static final kz SKY;
   public static final kz LIGHT_RGB;
   private static final kz[] s;
   private static final EnumEntries Y;
   private static int[] H;

   private kz() {
   }

   @NotNull
   public static EnumEntries k() {
      return Y;
   }

   private static final kz[] z() {
      return new kz[]{CUSTOM, SYNC, RGB, SKY, LIGHT_RGB};
   }

   static {
      long l = xf.a(2725707433239262555L, 2860015227458697842L, MethodHandles.lookup().lookupClass()).a(169513225903187L) ^ 38025626544574L;
      if (xm.a<"m">(-3544818758805809126L, l) != null) {
         xm.a<"m">(new int[3], -3571888215982552982L, l);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String sx = "WtQ,\u00fc\u00ccTtc\u00ad\u00ce\u00a4\u00ea+\u00b7\u00e1\b\u00bf\u009bq\u009e\u0011\r\u00c2\u001b\bn\u00cd\u001a\u00af\u00c9\u00de\u0003w";
      int k = "WtQ,\u00fc\u00ccTtc\u00ad\u00ce\u00a4\u00ea+\u00b7\u00e1\b\u00bf\u009bq\u009e\u0011\r\u00c2\u001b\bn\u00cd\u001a\u00af\u00c9\u00de\u0003w"
         .length();
      char c0 = 16;
      int i1 = -1;

      label32:
      while (true) {
         String s1 = sx.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     CUSTOM = new kz();
                     SYNC = new kz();
                     RGB = new kz();
                     SKY = new kz();
                     LIGHT_RGB = new kz();
                     s = z();
                     Y = EnumEntriesKt.enumEntries(s);
                     return;
                  }

                  c0 = sx.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = sx.charAt(i1);
                     continue label32;
                  }

                  sx = "l \u00fb<m\u00ae\u001f\u009b\b\u0092\u008du\u00f9\u00a5\u00b5\u008c\u00fa";
                  k = "l \u00fb<m\u00ae\u001f\u009b\b\u0092\u008du\u00f9\u00a5\u00b5\u008c\u00fa".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = sx.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void f(int[] var0) {
      H = var0;
   }

   public static int[] D() {
      return H;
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
