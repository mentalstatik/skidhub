package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum fu {
   public static final fu None;
   public static final fu Full;
   public static final fu Durability;
   private static final fu[] u;
   private static final EnumEntries G;

   private fu() {
   }

   @NotNull
   public static EnumEntries s() {
      return G;
   }

   private static final fu[] a() {
      return new fu[]{None, Full, Durability};
   }

   static {
      long i1 = xf.a(3870078460469330422L, -2870843471117489194L, MethodHandles.lookup().lookupClass()).a(114895334120782L) ^ 24002474213807L;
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
      String s = "\u00e9\bh;e@\u00e3\u0010\u00c4\u000f\u000f\u00da\u00e0/\fh\bf\u007fs\u00aa\u00ca\u00a4S/\b\u001b\u00c3\u00a6c\u00c0k\u00aa\u00e7";
      int l = "\u00e9\bh;e@\u00e3\u0010\u00c4\u000f\u000f\u00da\u00e0/\fh\bf\u007fs\u00aa\u00ca\u00a4S/\b\u001b\u00c3\u00a6c\u00c0k\u00aa\u00e7".length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            None = new fu();
            Full = new fu();
            Durability = new fu();
            u = a();
            G = EnumEntriesKt.enumEntries(u);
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
