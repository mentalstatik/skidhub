package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public enum oc {
   public static final oc DISTANCE;
   public static final oc FOV;
   public static final oc HEALTH;
   private static final oc[] T;
   private static final EnumEntries h;
   private static Module[] N;

   private oc() {
   }

   @NotNull
   public static EnumEntries I() {
      return h;
   }

   private static final oc[] Q() {
      return new oc[]{DISTANCE, FOV, HEALTH};
   }

   static {
      long i1 = xf.a(-9034317076690080193L, -8371592996500656333L, MethodHandles.lookup().lookupClass()).a(53730498850872L) ^ 21409826435336L;
      if (xm.a<"m">(464584062307596542L, i1) == null) {
         xm.a<"m">(new Module[4], 435179525188498172L, i1);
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
      String s = "\u00c3\u00b98?e/\u00a0a\u0010\u001a\u0095\"\u0005\u0085\u009e8\b\u0098\u0001\u00e3.\u00f5#S\u0095\b\u0006\u0087l\u00b2\u00c6T\\\u00c3";
      int l = "\u00c3\u00b98?e/\u00a0a\u0010\u001a\u0095\"\u0005\u0085\u009e8\b\u0098\u0001\u00e3.\u00f5#S\u0095\b\u0006\u0087l\u00b2\u00c6T\\\u00c3".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            DISTANCE = new oc();
            FOV = new oc();
            HEALTH = new oc();
            T = Q();
            h = EnumEntriesKt.enumEntries(T);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void u(Module[] var0) {
      N = var0;
   }

   public static Module[] U() {
      return N;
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
