package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum uv {
   public static final uv NORMAL;
   public static final uv SILENT;
   public static final uv INVENTORY_SILENT;
   public static final uv INVENTORY_NORMAL;
   public static final uv SILENT_FULL;
   public static final uv NORMAL_FULL;
   private static String H;
   private static final long a = xf.a(-3577925576871839566L, -4357060496587217623L, MethodHandles.lookup().lookupClass()).a(175956576395058L);
   private static final long b;

   private uv() {
   }

   @NotNull
   public static EnumEntries U() {
      return N;
   }

   static {
      long j1 = a ^ 50717058975442L;
      long k1 = j1 ^ 44259369665749L;
      if (xm.a<"m">(-7398608082514072069L, j1) != null) {
         xm.a<"m">("N5k5oc", -7364266271421235029L, j1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = ";{\u0000]M1O\u00cc\u00b7\u00a3xFb\u00a7S\r\u001c\u001e\u00b0#\u00c4.\u0015\u00aa\bT\t\u0091\u008b>=\u0081\u0006\u0010\u00c6\u00d5V\u00c4\u00c8m\nFv\u00f8_\u0098\u0083\u00e39\u00dd\u0010\u008a-\u0088,i\u00b4\u00b3\u0095\u0003*c\u0085*\u00b7\r*";
      int i1 = ";{\u0000]M1O\u00cc\u00b7\u00a3xFb\u00a7S\r\u001c\u001e\u00b0#\u00c4.\u0015\u00aa\bT\t\u0091\u008b>=\u0081\u0006\u0010\u00c6\u00d5V\u00c4\u00c8m\nFv\u00f8_\u0098\u0083\u00e39\u00dd\u0010\u008a-\u0088,i\u00b4\u00b3\u0095\u0003*c\u0085*\u00b7\r*"
         .length();
      char c0 = 24;
      int l1 = -1;

      label41:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((l1 += c0) >= i1) {
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -2389328892471270315L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long i2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     b = i2;
                     NORMAL = new uv();
                     SILENT = new uv();
                     INVENTORY_SILENT = new uv();
                     INVENTORY_NORMAL = new uv();
                     SILENT_FULL = new uv();
                     NORMAL_FULL = new uv();
                     N = EnumEntriesKt.enumEntries(e);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = s.charAt(l1);
                     continue label41;
                  }

                  s = "\u00bd\u00fedI\u00d9k\u000f`\u0018;{\u0000]M1O\u00cc\u00d3\u001e\u0004\u008a\u00ac)\u0087r)\u00bb\u00aea\u00e3\u00deM\u0019";
                  i1 = "\u00bd\u00fedI\u00d9k\u000f`\u0018;{\u0000]M1O\u00cc\u00d3\u001e\u0004\u008a\u00ac)\u0087r)\u00bb\u00aea\u00e3\u00deM\u0019".length();
                  c0 = '\b';
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   public static void d(String var0) {
      H = var0;
   }

   public static String Q() {
      return H;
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
