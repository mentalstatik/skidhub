package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum fj {
   public static final fj NORMAL;
   public static final fj NONE;
   public static final fj SILENT;
   private static final fj[] d;
   private static final EnumEntries V;

   private fj() {
   }

   @NotNull
   public static EnumEntries I() {
      return V;
   }

   private static final fj[] q() {
      return new fj[]{NORMAL, NONE, SILENT};
   }

   static {
      long i1 = xf.a(7208715304940170036L, 3786529938401432409L, MethodHandles.lookup().lookupClass()).a(227288613112031L) ^ 79503057038453L;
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
      String s = "\u00c3A\u00bf\u0098\u001b[n\u00dd\b\u0002\u008bB\u00a1G\u00b4\u001dj\b\u00a0y\u00a2\u00cc\u0003{\u00f1\u00b2";
      int l = "\u00c3A\u00bf\u0098\u001b[n\u00dd\b\u0002\u008bB\u00a1G\u00b4\u001dj\b\u00a0y\u00a2\u00cc\u0003{\u00f1\u00b2".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NORMAL = new fj();
            NONE = new fj();
            SILENT = new fj();
            d = q();
            V = EnumEntriesKt.enumEntries(d);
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
