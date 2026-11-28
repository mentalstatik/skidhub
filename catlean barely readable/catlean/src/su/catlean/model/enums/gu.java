package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum gu {
   public static final gu CLIENT;
   public static final gu SERVER;
   public static final gu PREDICT;
   private static final gu[] R;
   private static final EnumEntries w;
   private static String v;

   private gu() {
   }

   @NotNull
   public static EnumEntries r() {
      return w;
   }

   private static final gu[] X() {
      return new gu[]{CLIENT, SERVER, PREDICT};
   }

   static {
      long i1 = xf.a(3602517115388343135L, -4410692300873428894L, MethodHandles.lookup().lookupClass()).a(275299729706830L) ^ 121170448744968L;
      if (xm.a<"m">(-425607674836201034L, i1) == null) {
         xm.a<"m">("MxUqCb", -424786364187183861L, i1);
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
      String s = "\u00ea\u00daD\u008c_W\u00b3\u00ba\b7\u00e6\u00d1\u00cf\u00b5\u009d\u00fd\u00d9\b\u00ed-4\u000b\u00bc-U\u00fe";
      int l = "\u00ea\u00daD\u008c_W\u00b3\u00ba\b7\u00e6\u00d1\u00cf\u00b5\u009d\u00fd\u00d9\b\u00ed-4\u000b\u00bc-U\u00fe".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            CLIENT = new gu();
            SERVER = new gu();
            PREDICT = new gu();
            R = X();
            w = EnumEntriesKt.enumEntries(R);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void E(String var0) {
      v = var0;
   }

   public static String e() {
      return v;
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
