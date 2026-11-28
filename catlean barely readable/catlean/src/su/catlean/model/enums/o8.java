package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum o8 {
   public static final o8 VANILLA;
   public static final o8 PEARL;
   public static final o8 STEP;
   private static final o8[] R;
   private static final EnumEntries n;

   private o8() {
   }

   @NotNull
   public static EnumEntries c() {
      return n;
   }

   private static final o8[] Z() {
      return new o8[]{VANILLA, PEARL, STEP};
   }

   static {
      long i1 = xf.a(-516389068166257897L, -7666113780950048009L, MethodHandles.lookup().lookupClass()).a(268701274488018L) ^ 67055798728050L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "J\u00f5\u00b7\u00a4\u00f7\u00b3\u00c1:\b\u0081o\u00f6L\u00d3\t.\u0088\b\u00bcC\u008c\u0082\u0007\u00a2\u00be\u00b7";
      int l = "J\u00f5\u00b7\u00a4\u00f7\u00b3\u00c1:\b\u0081o\u00f6L\u00d3\t.\u0088\b\u00bcC\u008c\u0082\u0007\u00a2\u00be\u00b7".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            VANILLA = new o8();
            PEARL = new o8();
            STEP = new o8();
            R = Z();
            n = EnumEntriesKt.enumEntries(R);
            return;
         }

         c0 = s.charAt(j);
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
