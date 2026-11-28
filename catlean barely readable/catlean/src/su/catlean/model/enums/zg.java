package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum zg {
   public static final zg SINGLE;
   public static final zg DOUBLE_X;
   public static final zg DOUBLE_Z;
   public static final zg QUAD;

   private zg() {
   }

   @NotNull
   public static EnumEntries a() {
      return l;
   }

   static {
      long lx = xf.a(-5806900424911762860L, -9092081680587114214L, MethodHandles.lookup().lookupClass()).a(6681869939044L) ^ 13904764189959L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(lx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(lx << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = ";W\u00a8k\u009d\u00b1\u0007y\u0092\u00d2\u0004<\u00e7\u00e5{(\b\u00b3\u00c8\u00fb~2\u00cc\u00f1i";
      int k = ";W\u00a8k\u009d\u00b1\u0007y\u0092\u00d2\u0004<\u00e7\u00e5{(\b\u00b3\u00c8\u00fb~2\u00cc\u00f1i".length();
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
                     SINGLE = new zg();
                     DOUBLE_X = new zg();
                     DOUBLE_Z = new zg();
                     QUAD = new zg();
                     l = EnumEntriesKt.enumEntries(O);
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

                  s = "\b\u008a\u00e1\u00e5A\u00a9\u00b5;\u0016\u009c\u00fd\u001b\u0015Y\r\u00f7\b\u0011%q\u0086\u00f5\u00b2\u00d0\u00ed";
                  k = "\b\u008a\u00e1\u00e5A\u00a9\u00b5;\u0016\u009c\u00fd\u001b\u0015Y\r\u00f7\b\u0011%q\u0086\u00f5\u00b2\u00d0\u00ed".length();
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
