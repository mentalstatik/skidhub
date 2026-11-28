package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ds {
   public static final ds OFF;
   public static final ds COMETS;
   public static final ds SELECTION;
   public static final ds BLOOM_CIRCLE;
   private static final ds[] x;
   private static final EnumEntries p;
   private static int s;

   private ds() {
   }

   @NotNull
   public static EnumEntries d() {
      return p;
   }

   private static final ds[] A() {
      return new ds[]{OFF, COMETS, SELECTION, BLOOM_CIRCLE};
   }

   static {
      long l = xf.a(-3512024623354415996L, 2241905482117444778L, MethodHandles.lookup().lookupClass()).a(122244049554601L) ^ 30258408306554L;
      if (xm.a<"m">(4852719940298678925L, l) != 0) {
         xm.a<"m">(70, 4834747012844363034L, l);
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
      String sx = "\u0084)~\u00ca<%W\u00e0Q\u00c4\u0087\\\u00b3\u00eb\u001b\u0095\b1CR/cIG.";
      int k = "\u0084)~\u00ca<%W\u00e0Q\u00c4\u0087\\\u00b3\u00eb\u001b\u0095\b1CR/cIG.".length();
      char c0 = 16;
      int i1 = -1;

      label32:
      while (true) {
         String s1 = sx.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     OFF = new ds();
                     COMETS = new ds();
                     SELECTION = new ds();
                     BLOOM_CIRCLE = new ds();
                     x = A();
                     p = EnumEntriesKt.enumEntries(x);
                     return;
                  }

                  c0 = sx.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = sx.charAt(i1);
                     continue label32;
                  }

                  sx = "\u00acgB$h\u00bc\u0099\u00d56\u00a4\u00036\u00f4\u00f83\u00b8\b|_\u001bK\u00afk\u0093\u00da";
                  k = "\u00acgB$h\u00bc\u0099\u00d56\u00a4\u00036\u00f4\u00f83\u00b8\b|_\u001bK\u00afk\u0093\u00da".length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = sx.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void C(int var0) {
      s = var0;
   }

   public static int T() {
      return s;
   }

   public static int t() {
      int i = T();

      try {
         return i == 0 ? 111 : 0;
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
