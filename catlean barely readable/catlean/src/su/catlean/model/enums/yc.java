package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum yc {
   public static final yc VANILLA;
   public static final yc SEQUENTIAL;
   public static final yc GRIM;
   private static final yc[] n;
   private static final EnumEntries C;

   private yc() {
   }

   @NotNull
   public static EnumEntries b() {
      return C;
   }

   private static final yc[] j() {
      return new yc[]{VANILLA, SEQUENTIAL, GRIM};
   }

   static {
      long i1 = xf.a(-5836850350257245906L, -3958130791562777977L, MethodHandles.lookup().lookupClass()).a(221871300970753L) ^ 127687617864952L;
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
      String s = "o\u00f9D\u00dbI\u0014Y\u001a\u0010\u0080\u000bc!=\u00a9\u00d9\u000b\u00e6\u0086<b\u00ffr|\u008c\b\u00d3\u00e7\u00fb\u0091>\u00c3\u00b6\u00e6";
      int l = "o\u00f9D\u00dbI\u0014Y\u001a\u0010\u0080\u000bc!=\u00a9\u00d9\u000b\u00e6\u0086<b\u00ffr|\u008c\b\u00d3\u00e7\u00fb\u0091>\u00c3\u00b6\u00e6"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            VANILLA = new yc();
            SEQUENTIAL = new yc();
            GRIM = new yc();
            n = j();
            C = EnumEntriesKt.enumEntries(n);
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
