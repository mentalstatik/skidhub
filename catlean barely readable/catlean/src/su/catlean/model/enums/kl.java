package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum kl {
   public static final kl MIRROR;
   public static final kl DEFAULT;
   public static final kl BLOOM;
   public static final kl DOUBLE;
   public static final kl CAMOUFLAGE;
   private static final kl[] x;
   private static final EnumEntries S;
   private static String l;

   private kl() {
   }

   @NotNull
   public static EnumEntries I() {
      return S;
   }

   private static final kl[] S() {
      return new kl[]{MIRROR, DEFAULT, BLOOM, DOUBLE, CAMOUFLAGE};
   }

   static {
      long lx = xf.a(7854739253288964751L, -2372062304020177734L, MethodHandles.lookup().lookupClass()).a(58996376057310L) ^ 65250899896164L;
      if (xm.a<"m">(-4600926920016080333L, lx) != null) {
         xm.a<"m">("D9gcp", -4577721929223231552L, lx);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(lx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(lx << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "B^!\u00e5{6\u00fb\u00ca\u00a1\u00f6\u00c5\u0095\u00b2\u0000Y6\b]\u00c1\u0088\u00961\u00aasl\b\u00af]3\u00d1\u00b2F?e";
      int k = "B^!\u00e5{6\u00fb\u00ca\u00a1\u00f6\u00c5\u0095\u00b2\u0000Y6\b]\u00c1\u0088\u00961\u00aasl\b\u00af]3\u00d1\u00b2F?e".length();
      char c0 = 16;
      int i1 = -1;

      label32:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     MIRROR = new kl();
                     DEFAULT = new kl();
                     BLOOM = new kl();
                     DOUBLE = new kl();
                     CAMOUFLAGE = new kl();
                     x = S();
                     S = EnumEntriesKt.enumEntries(x);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label32;
                  }

                  s = "\u0082i\u00cb\u009d^\u00aa]\u00b1\b\u00ed\u00ea\u00fe\u0083T%\u00ff\u00ef";
                  k = "\u0082i\u00cb\u009d^\u00aa]\u00b1\b\u00ed\u00ea\u00fe\u0083T%\u00ff\u00ef".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void f(String var0) {
      l = var0;
   }

   public static String L() {
      return l;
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
