package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum _k {
   public static final _k BLAST;
   public static final _k PROTECTION;
   private static final _k[] C;
   private static final EnumEntries Q;

   private _k() {
   }

   @NotNull
   public static EnumEntries N() {
      return Q;
   }

   private static final _k[] O() {
      return new _k[]{BLAST, PROTECTION};
   }

   static {
      long i1 = xf.a(-6358039681931761061L, -1495983786832909612L, MethodHandles.lookup().lookupClass()).a(253796713850897L) ^ 1936071230475L;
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
      String s = "\u00fc'g\u00f0T\u00d8\u00a4X\u00b7\u008a\u00e2l;x\u00d7\u00d0\b\u00cb\b\u009c\u00a4\u00f4\u0082SI";
      int l = "\u00fc'g\u00f0T\u00d8\u00a4X\u00b7\u008a\u00e2l;x\u00d7\u00d0\b\u00cb\b\u009c\u00a4\u00f4\u0082SI".length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            BLAST = new _k();
            PROTECTION = new _k();
            C = O();
            Q = EnumEntriesKt.enumEntries(C);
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
