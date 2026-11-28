package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum i6 {
   public static final i6 SILENT;
   public static final i6 NORMAL;
   private static final i6[] K;
   private static final EnumEntries j;

   private i6() {
   }

   @NotNull
   public static EnumEntries s() {
      return j;
   }

   private static final i6[] O() {
      return new i6[]{SILENT, NORMAL};
   }

   static {
      long i1 = xf.a(-3004544816011900083L, -873693805380687607L, MethodHandles.lookup().lookupClass()).a(172778868227557L) ^ 28122686681794L;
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
      String s = "T\u00f3\t\u00c1\u00c2^_&\b\u00d4\u00a0;f1\u00bbZ>";
      int l = "T\u00f3\t\u00c1\u00c2^_&\b\u00d4\u00a0;f1\u00bbZ>".length();
      char c0 = '\b';
      int jx = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++jx, jx + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((jx += c0) >= l) {
            SILENT = new i6();
            NORMAL = new i6();
            K = O();
            j = EnumEntriesKt.enumEntries(K);
            return;
         }

         c0 = s.charAt(jx);
      }
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
