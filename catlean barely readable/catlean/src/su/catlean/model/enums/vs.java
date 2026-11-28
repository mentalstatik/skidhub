package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum vs {
   public static final vs Off;
   public static final vs Old;
   public static final vs New;
   public static final vs Motion;
   private static final vs[] C;
   private static final EnumEntries r;
   private static String[] l;

   private vs() {
   }

   @NotNull
   public static EnumEntries F() {
      return r;
   }

   private static final vs[] k() {
      return new vs[]{Off, Old, New, Motion};
   }

   static {
      long lx = xf.a(-7437101587826693627L, -2425319953576053455L, MethodHandles.lookup().lookupClass()).a(140024455432694L) ^ 98158746673390L;
      if (xm.a<"m">(-4276720146626021612L, lx) == null) {
         xm.a<"m">(new String[1], -4191567145579551744L, lx);
      }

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
      String s = "\u0010G\tZ\u00b2X\u00e2\u00c4\bJ\u00f2\u00dbLY\u0086\u00e3\u00f2";
      int k = "\u0010G\tZ\u00b2X\u00e2\u00c4\bJ\u00f2\u00dbLY\u0086\u00e3\u00f2".length();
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
                     Off = new vs();
                     Old = new vs();
                     New = new vs();
                     Motion = new vs();
                     C = k();
                     r = EnumEntriesKt.enumEntries(C);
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

                  s = "\u0082\u008f\u009e\u00bb@\u0089cU\b a\u00f2\u0002\u00bc\u0015\u00c4x";
                  k = "\u0082\u008f\u009e\u00bb@\u0089cU\b a\u00f2\u0002\u00bc\u0015\u00c4x".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void Q(String[] var0) {
      l = var0;
   }

   public static String[] x() {
      return l;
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
