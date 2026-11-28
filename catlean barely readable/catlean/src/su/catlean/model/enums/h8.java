package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum h8 {
   public static final h8 NORMAL;
   public static final h8 STRICT;
   public static final h8 OLD;
   public static final h8 NEW;
   private static final h8[] h;
   private static final EnumEntries r;
   private static boolean N;

   private h8() {
   }

   @NotNull
   public static EnumEntries G() {
      return r;
   }

   private static final h8[] M() {
      return new h8[]{NORMAL, STRICT, OLD, NEW};
   }

   static {
      long l = xf.a(-4629506910305202454L, -9016950606046518614L, MethodHandles.lookup().lookupClass()).a(179420428049833L) ^ 139561674236747L;
      if (!xm.a<"m">(-55775794021072295L, l)) {
         xm.a<"m">(true, -27988770494093511L, l);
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
      String s = "3h\u00eb\u00ff\u008eh2\u008d\b\u00a14\u00b2\u008f\u0093\u00fa\u00e1\u0086";
      int k = "3h\u00eb\u00ff\u008eh2\u008d\b\u00a14\u00b2\u008f\u0093\u00fa\u00e1\u0086".length();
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
                     NORMAL = new h8();
                     STRICT = new h8();
                     OLD = new h8();
                     NEW = new h8();
                     h = M();
                     r = EnumEntriesKt.enumEntries(h);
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

                  s = "\u00ea\u001e\u00eaVgn\u00aaL\b0\u00be3\u0089\u00e4\u00df\u00b8\u00ec";
                  k = "\u00ea\u001e\u00eaVgn\u00aaL\b0\u00be3\u0089\u00e4\u00df\u00b8\u00ec".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void M(boolean var0) {
      N = var0;
   }

   public static boolean s() {
      return N;
   }

   public static boolean Q() {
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
