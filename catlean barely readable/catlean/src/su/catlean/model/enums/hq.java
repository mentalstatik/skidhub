package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum hq {
   public static final hq Silent;
   public static final hq Normal;
   public static final hq Alternative;
   private static final hq[] s;
   private static final EnumEntries G;

   private hq() {
   }

   @NotNull
   public static EnumEntries l() {
      return G;
   }

   private static final hq[] d() {
      return new hq[]{Silent, Normal, Alternative};
   }

   static {
      long i1 = xf.a(3945422734554709675L, 3956445803414510367L, MethodHandles.lookup().lookupClass()).a(207453603981847L) ^ 109215157004804L;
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
      String sx = "\fB\u00a0v\u0091jL\f\u0010\u00d7\u009e\u00d6\u0092\u0094\u00bb;\u00ac\u0084}\u0014\u00ecM(\u0092\u0082\br\u00e9\u00d4\u0006\u00bc\u00b3\u00bf\u0002";
      int l = "\fB\u00a0v\u0091jL\f\u0010\u00d7\u009e\u00d6\u0092\u0094\u00bb;\u00ac\u0084}\u0014\u00ecM(\u0092\u0082\br\u00e9\u00d4\u0006\u00bc\u00b3\u00bf\u0002"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(sx.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Silent = new hq();
            Normal = new hq();
            Alternative = new hq();
            s = d();
            G = EnumEntriesKt.enumEntries(s);
            return;
         }

         c0 = sx.charAt(j);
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
