package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ck {
   public static final ck OFF;
   public static final ck TIMER;
   public static final ck BLOCK;
   private static final ck[] r;
   private static final EnumEntries M;

   private ck() {
   }

   @NotNull
   public static EnumEntries o() {
      return M;
   }

   private static final ck[] s() {
      return new ck[]{OFF, TIMER, BLOCK};
   }

   static {
      long i1 = xf.a(-9053417068535272897L, 2232841192617411651L, MethodHandles.lookup().lookupClass()).a(247499125021509L) ^ 59588333493877L;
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
      String s = "(\u00d9)\u00c7G\u001a\u0092\u00fe\b\u00a8\u0089\u00e2w\u00fe\bec\b3u\f\u00c3K\u0085l\u008e";
      int l = "(\u00d9)\u00c7G\u001a\u0092\u00fe\b\u00a8\u0089\u00e2w\u00fe\bec\b3u\f\u00c3K\u0085l\u008e".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            OFF = new ck();
            TIMER = new ck();
            BLOCK = new ck();
            r = s();
            M = EnumEntriesKt.enumEntries(r);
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
