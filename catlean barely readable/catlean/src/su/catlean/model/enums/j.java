package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum j {
   public static final j DEFAULT;
   public static final j RECT;
   public static final j FILL;
   private static final j[] l;
   private static final EnumEntries A;

   private j() {
   }

   @NotNull
   public static EnumEntries U() {
      return A;
   }

   private static final j[] f() {
      return new j[]{DEFAULT, RECT, FILL};
   }

   static {
      long i1 = xf.a(-5921905457304487143L, -908517256470787362L, MethodHandles.lookup().lookupClass()).a(264945960680654L) ^ 44054650120906L;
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
      String s = "9\u0018\u00c0\u0014\b[\u00ca\u008d\b7fi\u0007\u0098_\u00bb\u00d4\b\u00ed\u00bbPy\u00f1\u0003A\u001f";
      int lx = "9\u0018\u00c0\u0014\b[\u00ca\u008d\b7fi\u0007\u0098_\u00bb\u00d4\b\u00ed\u00bbPy\u00f1\u0003A\u001f".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= lx) {
            DEFAULT = new j();
            RECT = new j();
            FILL = new j();
            l = f();
            A = EnumEntriesKt.enumEntries(l);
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
