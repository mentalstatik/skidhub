package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum mc {
   public static final mc TIMER;
   public static final mc SOLID;
   public static final mc IGNORE;
   public static final mc FLY;
   private static final mc[] T;
   private static final EnumEntries F;
   private static String[] Q;

   private mc() {
   }

   @NotNull
   public static EnumEntries a() {
      return F;
   }

   private static final mc[] T() {
      return new mc[]{TIMER, SOLID, IGNORE, FLY};
   }

   static {
      long l = xf.a(5749293177035742223L, 5896502000164824107L, MethodHandles.lookup().lookupClass()).a(161595917921369L) ^ 28100128849849L;
      if (xm.a<"m">(2817663108982064499L, l) != null) {
         xm.a<"m">(new String[1], 2865062667349800702L, l);
      }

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
      String s = "g\u00ab\u00f3Z\u008c/X\u00d6\bM\u00daBk\u0015\u00ac\u00f4l";
      int k = "g\u00ab\u00f3Z\u008c/X\u00d6\bM\u00daBk\u0015\u00ac\u00f4l".length();
      char c0 = '\b';
      int i1 = -1;

      label32:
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
                     TIMER = new mc();
                     SOLID = new mc();
                     IGNORE = new mc();
                     FLY = new mc();
                     T = T();
                     F = EnumEntriesKt.enumEntries(T);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label32;
                  }

                  s = "\u00aaX\u001eg\u00f3!\u00eaU\b\u00e0e\u00b6^\u00049\u00b0>";
                  k = "\u00aaX\u001eg\u00f3!\u00eaU\b\u00e0e\u00b6^\u00049\u00b0>".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void e(String[] var0) {
      Q = var0;
   }

   public static String[] t() {
      return Q;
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
