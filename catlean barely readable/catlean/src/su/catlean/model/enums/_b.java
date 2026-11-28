package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum _b {
   public static final _b AUTO;
   public static final _b ALL;
   private static final _b[] H;
   private static final EnumEntries X;
   private static String[] y;

   private _b() {
   }

   @NotNull
   public static EnumEntries p() {
      return X;
   }

   private static final _b[] C() {
      return new _b[]{AUTO, ALL};
   }

   static {
      long i1 = xf.a(-7320530342266826679L, -4015410141138792087L, MethodHandles.lookup().lookupClass()).a(200741562069209L) ^ 129839904997726L;
      if (xm.a<"m">(2454160217868598950L, i1) != null) {
         xm.a<"m">(new String[4], 2546027626305858562L, i1);
      }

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
      String s = "\u00a8\u0005]\u0098\u00aa\\=\u0094\b\t\u00c5\u0017\u008e\u00e0J\u001e\u008a";
      int l = "\u00a8\u0005]\u0098\u00aa\\=\u0094\b\t\u00c5\u0017\u008e\u00e0J\u001e\u008a".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            AUTO = new _b();
            ALL = new _b();
            H = C();
            X = EnumEntriesKt.enumEntries(H);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void R(String[] var0) {
      y = var0;
   }

   public static String[] e() {
      return y;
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
