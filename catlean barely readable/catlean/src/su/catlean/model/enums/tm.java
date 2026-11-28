package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public enum tm {
   public static final tm Vanilla;
   public static final tm Strict;
   public static final tm AirPlace;
   public static final tm GRIM;
   private static Module[] f;

   private tm() {
   }

   @NotNull
   public static EnumEntries i() {
      return V;
   }

   static {
      long l = xf.a(-8597037347308180738L, 3076804784904051377L, MethodHandles.lookup().lookupClass()).a(219813013549252L) ^ 62016608293520L;
      if (xm.a<"m">(-4965081873576414792L, l) != null) {
         xm.a<"m">(new Module[3], -4928359592965959570L, l);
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
      String s = "\u009eL\u00a6\u00af<:wR\u0010\u00f8\u00d8Pi\u00ab\u00cb\u00d2t\u00d3\u00983\u00c8\u00ec\u0013\u00ae\u0004";
      int k = "\u009eL\u00a6\u00af<:wR\u0010\u00f8\u00d8Pi\u00ab\u00cb\u00d2t\u00d3\u00983\u00c8\u00ec\u0013\u00ae\u0004".length();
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
                     Vanilla = new tm();
                     Strict = new tm();
                     AirPlace = new tm();
                     GRIM = new tm();
                     V = EnumEntriesKt.enumEntries(z);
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

                  s = "\u00b4\u00ad&\u00a8\u001d\u001a`y\b\u00f6\u00c1\u0006\u0006\u00f7d\u001bD";
                  k = "\u00b4\u00ad&\u00a8\u001d\u001a`y\b\u00f6\u00c1\u0006\u0006\u00f7d\u001bD".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void v(Module[] var0) {
      f = var0;
   }

   public static Module[] x() {
      return f;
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
