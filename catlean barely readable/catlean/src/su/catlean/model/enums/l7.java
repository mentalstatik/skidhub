package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum l7 {
   public static final l7 ALWAYS;
   public static final l7 AIR_REBREAK;
   public static final l7 REBREAK;
   public static final l7 OFF;
   private static final l7[] o;
   private static final EnumEntries e;

   private l7() {
   }

   @NotNull
   public static EnumEntries h() {
      return e;
   }

   private static final l7[] Q() {
      return new l7[]{ALWAYS, AIR_REBREAK, REBREAK, OFF};
   }

   static {
      long l = xf.a(6457245492714834286L, 2556326948751302428L, MethodHandles.lookup().lookupClass()).a(126171268806452L) ^ 56776996702272L;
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
      String s = "\u00f1V\u00f8c\u00c8\u00af\u00a8\u00de\u00ea\u00e0\u0016\u0082]a'\u00dd\bU@n\u00d7$\u0091\u00aa\u009e";
      int k = "\u00f1V\u00f8c\u00c8\u00af\u00a8\u00de\u00ea\u00e0\u0016\u0082]a'\u00dd\bU@n\u00d7$\u0091\u00aa\u009e".length();
      char c0 = 16;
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
                     ALWAYS = new l7();
                     AIR_REBREAK = new l7();
                     REBREAK = new l7();
                     OFF = new l7();
                     o = Q();
                     e = EnumEntriesKt.enumEntries(o);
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

                  s = "\u001c\u00fe\u00dc\u001e$\u0013a5\b\u00bc\u0018\u0092\u0092H.q\u00d8";
                  k = "\u001c\u00fe\u00dc\u001e$\u0013a5\b\u00bc\u0018\u0092\u0092H.q\u00d8".length();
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
