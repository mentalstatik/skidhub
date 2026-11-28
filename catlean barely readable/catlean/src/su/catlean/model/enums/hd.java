package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum hd {
   public static final hd DEFAULT;
   public static final hd GROW;
   public static final hd SHRINK;
   public static final hd FILL;
   public static final hd EMPTY;
   private static final hd[] o;
   private static final EnumEntries O;

   private hd() {
   }

   @NotNull
   public static EnumEntries D() {
      return O;
   }

   private static final hd[] b() {
      return new hd[]{DEFAULT, GROW, SHRINK, FILL, EMPTY};
   }

   static {
      long l = xf.a(9089409278493679572L, 666495019115424070L, MethodHandles.lookup().lookupClass()).a(29031819286697L) ^ 46151009200959L;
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
      String s = "?tO\u0018j\u00e6't\b'\u00c1\u00b7\u00e8\u00add6Z\bf\u00e6V\u00f6Z} \u008c";
      int k = "?tO\u0018j\u00e6't\b'\u00c1\u00b7\u00e8\u00add6Z\bf\u00e6V\u00f6Z} \u008c".length();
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
                     DEFAULT = new hd();
                     GROW = new hd();
                     SHRINK = new hd();
                     FILL = new hd();
                     EMPTY = new hd();
                     o = b();
                     O = EnumEntriesKt.enumEntries(o);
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

                  s = "D\u00d2\u00ec\u00cb\u00c9\n<\u00b3\b?\u00cc%\u00af\u00bf}\u00ad\u00d0";
                  k = "D\u00d2\u00ec\u00cb\u00c9\n<\u00b3\b?\u00cc%\u00af\u00bf}\u00ad\u00d0".length();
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
