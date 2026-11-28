package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum iu {
   public static final iu Silent;
   public static final iu Normal;
   public static final iu Alternative;
   private static boolean H;

   private iu() {
   }

   @NotNull
   public static EnumEntries T() {
      return R;
   }

   static {
      long i1 = xf.a(4931966660317219239L, -37392514466893300L, MethodHandles.lookup().lookupClass()).a(102426970989199L) ^ 60105480773466L;
      if (!xm.a<"m">(-7038532086812144761L, i1)) {
         xm.a<"m">(true, -7036080239312868006L, i1);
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
      String sx = "50j\u008c\u00ff\u00b3\u001a\u00f5\b\u0011$R\u00e2\u00d1\u00df\u00ba\u00ee\u0010\u008c\u00b4?\u00dc\u00c2\u00b6oQ|\u00a3>\u0018\b\u00f1x\u00f5";
      int l = "50j\u008c\u00ff\u00b3\u001a\u00f5\b\u0011$R\u00e2\u00d1\u00df\u00ba\u00ee\u0010\u008c\u00b4?\u00dc\u00c2\u00b6oQ|\u00a3>\u0018\b\u00f1x\u00f5"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(sx.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Silent = new iu();
            Normal = new iu();
            Alternative = new iu();
            R = EnumEntriesKt.enumEntries(s);
            return;
         }

         c0 = sx.charAt(j);
      }
   }

   public static void P(boolean var0) {
      H = var0;
   }

   public static boolean j() {
      return H;
   }

   public static boolean l() {
      boolean flag = j();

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
