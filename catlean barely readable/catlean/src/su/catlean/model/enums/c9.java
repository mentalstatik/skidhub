package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum c9 {
   public static final c9 INVENTORY;
   public static final c9 ALWAYS;
   public static final c9 NOT_IN_INVENTORY;
   public static final c9 OFF;
   private static final c9[] K;
   private static final EnumEntries b;

   private c9() {
   }

   @NotNull
   public static EnumEntries Y() {
      return b;
   }

   private static final c9[] F() {
      return new c9[]{INVENTORY, ALWAYS, NOT_IN_INVENTORY, OFF};
   }

   static {
      long l = xf.a(-1339686637053514871L, -2110952690170739932L, MethodHandles.lookup().lookupClass()).a(24626283529717L) ^ 108211534488041L;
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
      String s = "\u00a3\u00c6x\u00e9\u001a\u0080Y,\u0010c\u00fc\b\u00fd\u00e6\u00a0<\u008ad\u0006\u0018\u008eY~Z\u001a";
      int k = "\u00a3\u00c6x\u00e9\u001a\u0080Y,\u0010c\u00fc\b\u00fd\u00e6\u00a0<\u008ad\u0006\u0018\u008eY~Z\u001a".length();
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
                     INVENTORY = new c9();
                     ALWAYS = new c9();
                     NOT_IN_INVENTORY = new c9();
                     OFF = new c9();
                     K = F();
                     b = EnumEntriesKt.enumEntries(K);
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

                  s = "\u0096\u00f3\nn\u00fe\u001a\u00e2\u00ed\u0018\u0001\u00ae\u00cf\u009a0\u00d0b\u00e2^\u00a8.0\n\u00fb\u00d4\u0081\u00e1\"\u0002\u0099\u0015b\u00ba\u001d";
                  k = "\u0096\u00f3\nn\u00fe\u001a\u00e2\u00ed\u0018\u0001\u00ae\u00cf\u009a0\u00d0b\u00e2^\u00a8.0\n\u00fb\u00d4\u0081\u00e1\"\u0002\u0099\u0015b\u00ba\u001d"
                     .length();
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
