package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum tv {
   public static final tv Legit;
   public static final tv Rage;
   public static final tv Off;
   private static final tv[] r;
   private static final EnumEntries F;

   private tv() {
   }

   @NotNull
   public static EnumEntries h() {
      return F;
   }

   private static final tv[] B() {
      return new tv[]{Legit, Rage, Off};
   }

   static {
      long i1 = xf.a(-1746179228656608520L, -659960360543715299L, MethodHandles.lookup().lookupClass()).a(177152250694268L) ^ 14811264227901L;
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
      String s = "l\u00c9(\u00d8\u0017\u00f6>(\b\u001c\u0016\u001d\u00cf\u00f6\u000f\u0010\u00b0\bf\u00d0\n\f\u00ae\u0080\u00b2\u00fb";
      int l = "l\u00c9(\u00d8\u0017\u00f6>(\b\u001c\u0016\u001d\u00cf\u00f6\u000f\u0010\u00b0\bf\u00d0\n\f\u00ae\u0080\u00b2\u00fb".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Legit = new tv();
            Rage = new tv();
            Off = new tv();
            r = B();
            F = EnumEntriesKt.enumEntries(r);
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
