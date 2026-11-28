package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ns {
   public static final ns Timer;
   public static final ns Motion;
   private static final ns[] p;
   private static final EnumEntries g;
   private static String c;

   private ns() {
   }

   @NotNull
   public static EnumEntries q() {
      return g;
   }

   private static final ns[] k() {
      return new ns[]{Timer, Motion};
   }

   static {
      long i1 = xf.a(-2258276621887441030L, 6639762903216847568L, MethodHandles.lookup().lookupClass()).a(160262018811855L) ^ 34706924362686L;
      if (xm.a<"m">(-1608496192974693509L, i1) == null) {
         xm.a<"m">("AXhfH", -1622999968989527575L, i1);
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
      String s = "\u00e5A\u00d5J\u00d6+\u00de\u00fa\b\u00f5\u00f2\u0012\u00e6P\u001dK\u009d";
      int l = "\u00e5A\u00d5J\u00d6+\u00de\u00fa\b\u00f5\u00f2\u0012\u00e6P\u001dK\u009d".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Timer = new ns();
            Motion = new ns();
            p = k();
            g = EnumEntriesKt.enumEntries(p);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void F(String var0) {
      c = var0;
   }

   public static String A() {
      return c;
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
