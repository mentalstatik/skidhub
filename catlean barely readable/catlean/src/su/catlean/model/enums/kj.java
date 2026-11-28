package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum kj {
   public static final kj VANILLA;
   public static final kj GRIM_SHULKER;
   public static final kj ELYTRA;
   private static final kj[] r;
   private static final EnumEntries h;

   private kj() {
   }

   @NotNull
   public static EnumEntries b() {
      return h;
   }

   private static final kj[] O() {
      return new kj[]{VANILLA, GRIM_SHULKER, ELYTRA};
   }

   static {
      long i1 = xf.a(9061307358410015021L, 6982593547748099690L, MethodHandles.lookup().lookupClass()).a(275643811341802L) ^ 51688501563303L;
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
      String s = "*Vv\u00ac\"\u00d1K\u00e2\b\u0010}\u00aah\u009bIT\t\u0010\u00e2D\u00eb\u009d\u00111\u00a7\u007f\u00cb\u00f6O\u00ebb\u0012/\u00a2";
      int l = "*Vv\u00ac\"\u00d1K\u00e2\b\u0010}\u00aah\u009bIT\t\u0010\u00e2D\u00eb\u009d\u00111\u00a7\u007f\u00cb\u00f6O\u00ebb\u0012/\u00a2".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            VANILLA = new kj();
            GRIM_SHULKER = new kj();
            ELYTRA = new kj();
            r = O();
            h = EnumEntriesKt.enumEntries(r);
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
