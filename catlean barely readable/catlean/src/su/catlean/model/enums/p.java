package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum p {
   public static final p SHADER;
   public static final p FILL;
   public static final p LINE;
   public static final p BOTH;
   public static final p NONE;

   private p() {
   }

   @NotNull
   public static EnumEntries l() {
      return D;
   }

   static {
      long l = xf.a(1033378291329997893L, -2946924264496355905L, MethodHandles.lookup().lookupClass()).a(199296137543746L) ^ 60004177944954L;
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
      String s = "q`$\u0086\u00fd\u00bb\u00b1^\bc'-BK8?\u00f9\b\u00d5\u0006(\u00c7\u00a2\u00cb\u00e5\u00a5";
      int k = "q`$\u0086\u00fd\u00bb\u00b1^\bc'-BK8?\u00f9\b\u00d5\u0006(\u00c7\u00a2\u00cb\u00e5\u00a5".length();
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
                     SHADER = new p();
                     FILL = new p();
                     LINE = new p();
                     BOTH = new p();
                     NONE = new p();
                     D = EnumEntriesKt.enumEntries(w);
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

                  s = "\u0089\u007f\u00fe\u00b1-C\u00d7\u00ac\b\u0094\u00a1\u00be\u00e9\u00a5\u00f1~'";
                  k = "\u0089\u007f\u00fe\u00b1-C\u00d7\u00ac\b\u0094\u00a1\u00be\u00e9\u00a5\u00f1~'".length();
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
