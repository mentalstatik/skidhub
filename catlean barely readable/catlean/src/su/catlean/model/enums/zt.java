package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum zt {
   public static final zt ON;
   public static final zt ANONYMOUSLY;
   public static final zt OFF;
   private static final zt[] b;
   private static final EnumEntries P;
   private static int Y;

   private zt() {
   }

   @NotNull
   public static EnumEntries u() {
      return P;
   }

   private static final zt[] F() {
      return new zt[]{ON, ANONYMOUSLY, OFF};
   }

   static {
      long i1 = xf.a(6747962346363015988L, -4757004729364412546L, MethodHandles.lookup().lookupClass()).a(190772952563037L) ^ 6992411983669L;
      if (xm.a<"m">(-7461364372490807067L, i1) != 0) {
         xm.a<"m">(102, -7464847015611084196L, i1);
      }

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
      String s = "\u001f\u00aa\u00e4\u00ce\u00e3\u0004\u0012}\u00d9\u000e\u00c7/\u00d8r5B\b\u00e2\u0086>\u00e2YUj\u00a2\b\u00e5\u00fb\u008b\u00c8\u00c1\u008f\u0093x";
      int l = "\u001f\u00aa\u00e4\u00ce\u00e3\u0004\u0012}\u00d9\u000e\u00c7/\u00d8r5B\b\u00e2\u0086>\u00e2YUj\u00a2\b\u00e5\u00fb\u008b\u00c8\u00c1\u008f\u0093x"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            ON = new zt();
            ANONYMOUSLY = new zt();
            OFF = new zt();
            b = F();
            P = EnumEntriesKt.enumEntries(b);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void f(int var0) {
      Y = var0;
   }

   public static int A() {
      return Y;
   }

   public static int K() {
      int i = A();

      try {
         return i == 0 ? 117 : 0;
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
