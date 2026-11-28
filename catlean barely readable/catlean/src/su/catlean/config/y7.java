package su.catlean.config;

import java.io.File;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.enums.p;

public final class y7 {
   @NotNull
   private static final File q;
   @NotNull
   private static final File K;
   @NotNull
   private static final File h;
   @NotNull
   private static final File[] X;
   private static boolean W;

   @NotNull
   public static final File b() {
      return q;
   }

   @NotNull
   public static final File q() {
      return K;
   }

   @NotNull
   public static final File i() {
      return h;
   }

   @NotNull
   public static final File[] C() {
      return X;
   }

   static {
      long l = xf.a(4181763420067454495L, -6193564930243703907L, MethodHandles.lookup().lookupClass()).a(83219762409286L) ^ 56341665703481L;
      if (xm.a<"m">(8663851536940905596L, l)) {
         xm.a<"m">(true, 8648246191215115550L, l);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = "\u00e9\u00ff\u00ff\u000bhP*\u00a3\u0010\u0093\u00deur\u00f4ZWQs\b\thH\u001c\u00cb7";
      int k = "\u00e9\u00ff\u00ff\u000bhP*\u00a3\u0010\u0093\u00deur\u00f4ZWQs\b\thH\u001c\u00cb7".length();
      char c0 = '\b';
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
                     q = new File(System.getProperty(astring[1]) + astring[0]);
                     K = new File(q + astring[2]);
                     h = new File(q + astring[3]);
                     File[] afile = new File[]{q, K, h};
                     X = afile;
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

                  s = "8Y@p\u0091\u00d1\u00e2D\u00dd\u00b1\u0004\u0097\u0016\u00da\u0019H\u0010\u0098\u00bd\u00a3\u00a9\u00ce\u00ca\u00bc\u00d0\u0013\u00a6\u00f9\u0091\u009b\u00f1\u008b\u008d";
                  k = "8Y@p\u0091\u00d1\u00e2D\u00dd\u00b1\u0004\u0097\u0016\u00da\u0019H\u0010\u0098\u00bd\u00a3\u00a9\u00ce\u00ca\u00bc\u00d0\u0013\u00a6\u00f9\u0091\u009b\u00f1\u008b\u008d"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void E(boolean var0) {
      W = var0;
   }

   public static boolean s() {
      return W;
   }

   public static boolean M() {
      boolean flag = s();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
