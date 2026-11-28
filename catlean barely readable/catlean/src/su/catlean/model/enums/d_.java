package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum d_ {
   public static final d_ NCP;
   public static final d_ TIMER;
   private static final d_[] V;
   private static final EnumEntries g;
   private static boolean C;

   private d_() {
   }

   @NotNull
   public static EnumEntries G() {
      return g;
   }

   private static final d_[] w() {
      return new d_[]{NCP, TIMER};
   }

   static {
      long i1 = xf.a(-499886441791790845L, 2043679108261061559L, MethodHandles.lookup().lookupClass()).a(145292698871101L) ^ 84109148621831L;
      if (xm.a<"m">(-3021142681468091721L, i1)) {
         xm.a<"m">(true, -2910424607493611304L, i1);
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
      String s = "\u0092\u00a7\u00fe\u00d6_d\u0016\u00ec\b\u00c6\u00af\u000e\u001c0\u00f3\u00fe\u00f3";
      int l = "\u0092\u00a7\u00fe\u00d6_d\u0016\u00ec\b\u00c6\u00af\u000e\u001c0\u00f3\u00fe\u00f3".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NCP = new d_();
            TIMER = new d_();
            V = w();
            g = EnumEntriesKt.enumEntries(V);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void v(boolean var0) {
      C = var0;
   }

   public static boolean z() {
      return C;
   }

   public static boolean H() {
      boolean flag = z();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
