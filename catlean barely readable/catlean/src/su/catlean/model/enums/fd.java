package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum fd {
   public static final fd LackOfRegen;
   public static final fd Health;
   private static final fd[] m;
   private static final EnumEntries G;

   private fd() {
   }

   @NotNull
   public static EnumEntries k() {
      return G;
   }

   private static final fd[] x() {
      return new fd[]{LackOfRegen, Health};
   }

   static {
      long i1 = xf.a(-8768984206658651903L, -8226459529661287457L, MethodHandles.lookup().lookupClass()).a(89502511618461L) ^ 21135500953961L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k = 0;
      String s = "\u00f0*\u00bb8j\u00c4\u0016\u00ba\u0010\u001a\u00d9\u001c\u00e6(\u0097\u00f4\u00ac\u00eb\u00ec\u0084\u0085\u00c4\u00fa\u00b2n";
      int l = "\u00f0*\u00bb8j\u00c4\u0016\u00ba\u0010\u001a\u00d9\u001c\u00e6(\u0097\u00f4\u00ac\u00eb\u00ec\u0084\u0085\u00c4\u00fa\u00b2n".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            LackOfRegen = new fd();
            Health = new fd();
            m = x();
            G = EnumEntriesKt.enumEntries(m);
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
