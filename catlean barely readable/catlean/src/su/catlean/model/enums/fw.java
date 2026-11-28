package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum fw {
   public static final fw CENTER;
   public static final fw EYES;
   public static final fw CLOSEST;
   public static final fw ROAMING;
   public static final fw RUST;
   private static final fw[] W;
   private static final EnumEntries n;

   private fw() {
   }

   @NotNull
   public static EnumEntries A() {
      return n;
   }

   private static final fw[] G() {
      return new fw[]{CENTER, EYES, CLOSEST, ROAMING, RUST};
   }

   static {
      long l = xf.a(138916469035213209L, -3355240836453160720L, MethodHandles.lookup().lookupClass()).a(131926767717588L) ^ 30502597561073L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u000b\u00f1!\u00c1\u00b8\u00db]\u00dc\b\u001bW\u00c2aT\u0097\"\t\b\u009a\u00e1\u00b6\u0085~kV\u00e7";
      int k = "\u000b\u00f1!\u00c1\u00b8\u00db]\u00dc\b\u001bW\u00c2aT\u0097\"\t\b\u009a\u00e1\u00b6\u0085~kV\u00e7".length();
      char c0 = '\b';
      int i1 = -1;

      label28:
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
                     CENTER = new fw();
                     EYES = new fw();
                     CLOSEST = new fw();
                     ROAMING = new fw();
                     RUST = new fw();
                     W = G();
                     n = EnumEntriesKt.enumEntries(W);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label28;
                  }

                  s = "\u00bb\u00b8c\u008e\u0085\u0088p+\bzI9 \u0003\u00bc:\u0010";
                  k = "\u00bb\u00b8c\u008e\u0085\u0088p+\bzI9 \u0003\u00bc:\u0010".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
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
