package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum i2 {
   public static final i2 NONE;
   public static final i2 WHITE_LIST;
   public static final i2 BLACK_LIST;
   private static final i2[] o;
   private static final EnumEntries e;

   private i2() {
   }

   @NotNull
   public static EnumEntries h() {
      return e;
   }

   private static final i2[] n() {
      return new i2[]{NONE, WHITE_LIST, BLACK_LIST};
   }

   static {
      long i1 = xf.a(754866566023202769L, -7754121001328342306L, MethodHandles.lookup().lookupClass()).a(75330692550608L) ^ 82581016261458L;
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
      String s = "\u00ae\u00ec\u00c0\u00c4\u0014\u00aa\u0018$b\f`\u00fe\bX)\u000b\bmD\u00a4 V\u00cf\u00ec\u0006\u0010\u00fe|\u00ca1\u00fd\u0003ON\u00f9A\u00dd\u00e3\u00fd\u00eaj\u00be";
      int l = "\u00ae\u00ec\u00c0\u00c4\u0014\u00aa\u0018$b\f`\u00fe\bX)\u000b\bmD\u00a4 V\u00cf\u00ec\u0006\u0010\u00fe|\u00ca1\u00fd\u0003ON\u00f9A\u00dd\u00e3\u00fd\u00eaj\u00be"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NONE = new i2();
            WHITE_LIST = new i2();
            BLACK_LIST = new i2();
            o = n();
            e = EnumEntriesKt.enumEntries(o);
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
