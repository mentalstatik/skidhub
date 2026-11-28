package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum tp {
   public static final tp PAUSE;
   public static final tp GRIM;
   public static final tp RESET;
   public static final tp NONE;
   private static final tp[] Y;
   private static final EnumEntries O;

   private tp() {
   }

   @NotNull
   public static EnumEntries m() {
      return O;
   }

   private static final tp[] u() {
      return new tp[]{PAUSE, GRIM, RESET, NONE};
   }

   static {
      long l = xf.a(-8495162382933778035L, -4020131058037094766L, MethodHandles.lookup().lookupClass()).a(71656384596274L) ^ 40563042818924L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = "d\u0014b\u00c2\u00d1[\u00b2\u0088\b\u0018\u001e~\u00a1\u00a4\u0001U\u00e8";
      int k = "d\u0014b\u00c2\u00d1[\u00b2\u0088\b\u0018\u001e~\u00a1\u00a4\u0001U\u00e8".length();
      char c0 = '\b';
      int i1 = -1;

      label28:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     PAUSE = new tp();
                     GRIM = new tp();
                     RESET = new tp();
                     NONE = new tp();
                     Y = u();
                     O = EnumEntriesKt.enumEntries(Y);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label28;
                  }

                  s = "\u00a4\rQ\u009d\u00a4mC\u0088\b:\u008bK\u0017N\r\u00a6\u0002";
                  k = "\u00a4\rQ\u009d\u00a4mC\u0088\b:\u008bK\u0017N\r\u00a6\u0002".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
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
