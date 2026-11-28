package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum d6 {
   public static final d6 KIT;
   public static final d6 HOME;
   public static final d6 BACK;
   public static final d6 CUSTOM;
   private static final d6[] E;
   private static final EnumEntries x;

   private d6() {
   }

   @NotNull
   public static EnumEntries F() {
      return x;
   }

   private static final d6[] B() {
      return new d6[]{KIT, HOME, BACK, CUSTOM};
   }

   static {
      long l = xf.a(-59649629802504820L, -6802378961029189727L, MethodHandles.lookup().lookupClass()).a(195378340009413L) ^ 37065747510490L;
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
      String s = "\u00f7\u0002\u0002,\u0005\u009dL\u00f7\bE\u0094\u00ee\u00c7d\u0098\u001a\u00a0";
      int k = "\u00f7\u0002\u0002,\u0005\u009dL\u00f7\bE\u0094\u00ee\u00c7d\u0098\u001a\u00a0".length();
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
                     KIT = new d6();
                     HOME = new d6();
                     BACK = new d6();
                     CUSTOM = new d6();
                     E = B();
                     x = EnumEntriesKt.enumEntries(E);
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

                  s = ":\u00b6w\u00c0\u0012\u00e0\u00f6\u0092\by \u00f1\u0017e\u009f\u00ec]";
                  k = ":\u00b6w\u00c0\u0012\u00e0\u00f6\u0092\by \u00f1\u0017e\u009f\u00ec]".length();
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
