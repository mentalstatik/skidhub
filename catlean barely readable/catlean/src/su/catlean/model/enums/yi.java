package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum yi {
   public static final yi Cancel;
   public static final yi Custom;
   public static final yi OldGrim;
   public static final yi GrimNew;
   private static final yi[] Y;
   private static final EnumEntries Q;
   private static String x;

   private yi() {
   }

   @NotNull
   public static EnumEntries i() {
      return Q;
   }

   private static final yi[] e() {
      return new yi[]{Cancel, Custom, OldGrim, GrimNew};
   }

   static {
      long l = xf.a(7693852762848446570L, 5530739357706727646L, MethodHandles.lookup().lookupClass()).a(120689884948987L) ^ 29109135141906L;
      if (xm.a<"m">(-2606456330659574003L, l) == null) {
         xm.a<"m">("QAjetc", -2631018350274393024L, l);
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
      String s = "\b|\u0089\u00b9\u0006\u00c95)\b\u00a06\u00ba\b\u00f9Ew\u001e";
      int k = "\b|\u0089\u00b9\u0006\u00c95)\b\u00a06\u00ba\b\u00f9Ew\u001e".length();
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
                     Cancel = new yi();
                     Custom = new yi();
                     OldGrim = new yi();
                     GrimNew = new yi();
                     Y = e();
                     Q = EnumEntriesKt.enumEntries(Y);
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

                  s = "\u009ehq.*\u0085\u00db\u00e5\b)\u00ed>\u0090\u00e3j\u008d_";
                  k = "\u009ehq.*\u0085\u00db\u00e5\b)\u00ed>\u0090\u00e3j\u008d_".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void C(String var0) {
      x = var0;
   }

   public static String O() {
      return x;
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
