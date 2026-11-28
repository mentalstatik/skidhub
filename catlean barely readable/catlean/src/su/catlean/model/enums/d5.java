package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum d5 {
   public static final d5 SINGLE;
   public static final d5 RGB;
   public static final d5 DOUBLE;
   public static final d5 DOUBLE_UP;
   public static final d5 TV;
   private static final d5[] u;
   private static final EnumEntries W;

   private d5() {
   }

   @NotNull
   public static EnumEntries d() {
      return W;
   }

   private static final d5[] S() {
      return new d5[]{SINGLE, RGB, DOUBLE, DOUBLE_UP, TV};
   }

   static {
      long l = xf.a(8206464084591669754L, -3471027922469487878L, MethodHandles.lookup().lookupClass()).a(170789450802818L) ^ 33876105804639L;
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
      String s = "\u00806\u00f3\u00e7\u0000\u00aa\u00987\bJe&%9\u0004*\u00a3\bn\u00a3kB\u0096\u00ff\u00c3I";
      int k = "\u00806\u00f3\u00e7\u0000\u00aa\u00987\bJe&%9\u0004*\u00a3\bn\u00a3kB\u0096\u00ff\u00c3I".length();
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
                     SINGLE = new d5();
                     RGB = new d5();
                     DOUBLE = new d5();
                     DOUBLE_UP = new d5();
                     TV = new d5();
                     u = S();
                     W = EnumEntriesKt.enumEntries(u);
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

                  s = "\u00c7yzl\u00ea\u00a3\u00aa\u008dT\u000f_>\u00bf\u000f\u00f9\u0003\b\u00e3V\u0012\u0083\u00c0\u00ad\u007f\u00c0";
                  k = "\u00c7yzl\u00ea\u00a3\u00aa\u008dT\u000f_>\u00bf\u000f\u00f9\u0003\b\u00e3V\u0012\u0083\u00c0\u00ad\u007f\u00c0".length();
                  c0 = 16;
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
