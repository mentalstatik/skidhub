package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum _n {
   @NotNull
   private final v0 D;
   public static final _n ARROWS_1;
   public static final _n ARROWS_2;
   public static final _n ARROWS_3;
   public static final _n ARROWS_4;
   public static final _n ARROWS_5;
   public static final _n LINES;
   private static final _n[] o;
   private static final EnumEntries f;
   private static int[] A;
   private static final long a = xf.a(171866640571081940L, 5357658430369857806L, MethodHandles.lookup().lookupClass()).a(225979765370173L);
   private static final long b;

   private _n(v0 var3) {
      this.D = var3;
   }

   @NotNull
   public final v0 Y() {
      return this.D;
   }

   @NotNull
   public static EnumEntries d() {
      return f;
   }

   private static final _n[] Q(char var0, int var1, int var2) {
      long i = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ a;
      _n[] a_n = new _n[(int)b];
      a_n[0] = ARROWS_1;
      a_n[1] = ARROWS_2;
      a_n[2] = ARROWS_3;
      a_n[3] = ARROWS_4;
      a_n[4] = ARROWS_5;
      a_n[5] = LINES;
      return a_n;
   }

   static {
      long j1 = a ^ 64078026940183L;
      long l2 = j1 ^ 27954686874531L;
      int k1 = (int)((j1 ^ 27954686874531L) >>> 48);
      int l1 = (int)((j1 ^ 27954686874531L) << 16 >>> 32);
      int i2 = (int)(l2 << 48 >>> 48);
      if (xm.a<"m">(-1973931900803497176L, j1) == null) {
         xm.a<"m">(new int[4], -1984693974901542055L, j1);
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
      String s = "\u0081Q\u00d9[\u000b\u007f\u0082\u008b\u00101\u00ce\u00d9\u00efM=_\u00bfx\u00d9\u00eb\u00ba\u00e56\u00e4\u00e5\u0010%\u00cd<\u00bf\u009fj\u00cf\u00a8A\u00c0\u00dcs]\u001cj\u00d7\u0010\u00c3\u001eaHqL\u00df\u00f3\u00dc9x\u008c\u00c3\u008a.\u00af";
      int i1 = "\u0081Q\u00d9[\u000b\u007f\u0082\u008b\u00101\u00ce\u00d9\u00efM=_\u00bfx\u00d9\u00eb\u00ba\u00e56\u00e4\u00e5\u0010%\u00cd<\u00bf\u009fj\u00cf\u00a8A\u00c0\u00dcs]\u001cj\u00d7\u0010\u00c3\u001eaHqL\u00df\u00f3\u00dc9x\u008c\u00c3\u008a.\u00af"
         .length();
      char c0 = '\b';
      int j2 = -1;

      label41:
      while (true) {
         String s1 = s.substring(++j2, j2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((j2 += c0) >= i1) {
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 5849030832861136696L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long k2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     b = k2;
                     ARROWS_1 = new _n(v0.TRIANGLE1);
                     ARROWS_2 = new _n(v0.TRIANGLE2);
                     ARROWS_3 = new _n(v0.TRIANGLE3);
                     ARROWS_4 = new _n(v0.TRIANGLE4);
                     ARROWS_5 = new _n(v0.TRIANGLE5);
                     LINES = new _n(v0.TRIANGLE1);
                     o = Q((char)k1, l1, i2);
                     f = EnumEntriesKt.enumEntries(o);
                     return;
                  }

                  c0 = s.charAt(j2);
                  break;
               default:
                  astring[l++] = s2;
                  if ((j2 += c0) < i1) {
                     c0 = s.charAt(j2);
                     continue label41;
                  }

                  s = "Y{\u00e3\u00f9\u00ab\u00b6H#\u00e7j\u00a3\u00bc$\u0092\u00c0\u0092\u0010\u009c\u0095\u00fc\n#:\u00a4\u001e\u00b1\u009e\u00c7`F\u001c\u00ab\u00ef";
                  i1 = "Y{\u00e3\u00f9\u00ab\u00b6H#\u00e7j\u00a3\u00bc$\u0092\u00c0\u0092\u0010\u009c\u0095\u00fc\n#:\u00a4\u001e\u00b1\u009e\u00c7`F\u001c\u00ab\u00ef"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
      }
   }

   public static void o(int[] var0) {
      A = var0;
   }

   public static int[] E() {
      return A;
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
