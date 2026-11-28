package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum nu {
   public static final nu DEFAULT;
   public static final nu SHADER;
   public static final nu OFF;
   private static final nu[] I;
   private static final EnumEntries W;

   private nu() {
   }

   @NotNull
   public static EnumEntries D() {
      return W;
   }

   private static final nu[] c() {
      return new nu[]{DEFAULT, SHADER, OFF};
   }

   static {
      long i1 = xf.a(483904181357210022L, -290048588758067094L, MethodHandles.lookup().lookupClass()).a(92737247039268L) ^ 25747332546916L;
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
      String s = ".\u0002J\u0010#P\u0012\u000b\b:5\u00cd\u00e1\u00d9\u00f2Ce\b\u00cbD\u0006:\u0084!\u00aa\u0015";
      int l = ".\u0002J\u0010#P\u0012\u000b\b:5\u00cd\u00e1\u00d9\u00f2Ce\b\u00cbD\u0006:\u0084!\u00aa\u0015".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            DEFAULT = new nu();
            SHADER = new nu();
            OFF = new nu();
            I = c();
            W = EnumEntriesKt.enumEntries(I);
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
