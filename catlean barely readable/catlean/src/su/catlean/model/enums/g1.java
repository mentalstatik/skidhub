package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum g1 {
   public static final g1 VANILLA;
   public static final g1 SEQUENTIAL;
   private static final g1[] L;
   private static final EnumEntries C;

   private g1() {
   }

   @NotNull
   public static EnumEntries x() {
      return C;
   }

   private static final g1[] J() {
      return new g1[]{VANILLA, SEQUENTIAL};
   }

   static {
      long i1 = xf.a(-3178836279439094668L, 6653966710757167838L, MethodHandles.lookup().lookupClass()).a(225290304017712L) ^ 23450792557512L;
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
      String s = "\u0084\u00a6\u0013\u00d0Nl\u0002Z\u0010\u001f\u00ee\u00f3\u001a\u00e2\u00b8\u00b9\u00c8b\u00e5L\u00e4v-\u0096\u00ec";
      int l = "\u0084\u00a6\u0013\u00d0Nl\u0002Z\u0010\u001f\u00ee\u00f3\u001a\u00e2\u00b8\u00b9\u00c8b\u00e5L\u00e4v-\u0096\u00ec".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            VANILLA = new g1();
            SEQUENTIAL = new g1();
            L = J();
            C = EnumEntriesKt.enumEntries(L);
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
