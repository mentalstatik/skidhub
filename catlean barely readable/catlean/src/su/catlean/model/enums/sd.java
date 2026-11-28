package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum sd {
   public static final sd DEFAULT;
   public static final sd MATRIX;
   public static final sd MATRIX_2;
   public static final sd WATER_BUCKET;
   public static final sd FT_FENCE;
   private static final sd[] q;
   private static final EnumEntries D;
   private static int v;

   private sd() {
   }

   @NotNull
   public static EnumEntries I() {
      return D;
   }

   private static final sd[] c() {
      return new sd[]{DEFAULT, MATRIX, MATRIX_2, WATER_BUCKET, FT_FENCE};
   }

   static {
      long l = xf.a(3669754637741469346L, 8052039196746382463L, MethodHandles.lookup().lookupClass()).a(94381340899810L) ^ 61025473988973L;
      if (xm.a<"m">(5953461166076098465L, l) == 0) {
         xm.a<"m">(78, 5936198649142756005L, l);
      }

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
      String s = "\u00e9\u00a6\u00ca\u00e1\u0010ud\u009d\u0010a\u00b6\u0092\u009bK\u00fc\u00e2#\u00e0\u001a\u00ab\u00ad\u00fa\u00007\u0019\b\u00fb\u00148Q\u000e\u009c\u009e\u0016";
      int k = "\u00e9\u00a6\u00ca\u00e1\u0010ud\u009d\u0010a\u00b6\u0092\u009bK\u00fc\u00e2#\u00e0\u001a\u00ab\u00ad\u00fa\u00007\u0019\b\u00fb\u00148Q\u000e\u009c\u009e\u0016"
         .length();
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
                     DEFAULT = new sd();
                     MATRIX = new sd();
                     MATRIX_2 = new sd();
                     WATER_BUCKET = new sd();
                     FT_FENCE = new sd();
                     q = c();
                     D = EnumEntriesKt.enumEntries(q);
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

                  s = "\u00ee\t\u0097r\u00d7\u009a\u00cd\u00ff(d\u00ae\u00b1?\u00db\u0090&\u0010\u00ca\u008b\u0099\u0005\u00b2\u00c08\u00dc\u00c9\u0013\"\u001f\u00ce0\u00f5\u00f8";
                  k = "\u00ee\t\u0097r\u00d7\u009a\u00cd\u00ff(d\u00ae\u00b1?\u00db\u0090&\u0010\u00ca\u008b\u0099\u0005\u00b2\u00c08\u00dc\u00c9\u0013\"\u001f\u00ce0\u00f5\u00f8"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void w(int var0) {
      v = var0;
   }

   public static int d() {
      return v;
   }

   public static int w() {
      int i = d();

      try {
         return i == 0 ? 110 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
