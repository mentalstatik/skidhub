package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum m3 {
   public static final m3 Block;
   public static final m3 Shrink;
   public static final m3 Grow;
   private static final m3[] O;
   private static final EnumEntries L;

   private m3() {
   }

   @NotNull
   public static EnumEntries l() {
      return L;
   }

   private static final m3[] s() {
      return new m3[]{Block, Shrink, Grow};
   }

   static {
      long i1 = xf.a(1344807320804465663L, 4353819543945433607L, MethodHandles.lookup().lookupClass()).a(80098554399952L) ^ 21937217868173L;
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
      String s = "'Y\u001ef\u0011\u00d2\u00c3\u00e5\b\u0012]\u008f\u00c6\u00ce)\u0013\u008d\b\u0080\u00f9\u0003\u00d5\u00f0\u00d0\u00e9\u00e8";
      int l = "'Y\u001ef\u0011\u00d2\u00c3\u00e5\b\u0012]\u008f\u00c6\u00ce)\u0013\u008d\b\u0080\u00f9\u0003\u00d5\u00f0\u00d0\u00e9\u00e8".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Block = new m3();
            Shrink = new m3();
            Grow = new m3();
            O = s();
            L = EnumEntriesKt.enumEntries(O);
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
