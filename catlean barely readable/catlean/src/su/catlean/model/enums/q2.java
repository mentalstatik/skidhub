package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum q2 {
   public static final q2 NONE;
   public static final q2 DISABLE_CLICKS;
   public static final q2 STRICT_NCP;
   public static final q2 STRICT_NCP_2;
   public static final q2 MATRIX_NCP;
   public static final q2 LEGIT;
   private static final q2[] d;
   private static final EnumEntries w;
   private static int p;
   private static final long a = xf.a(5638594517098524769L, 7892157481830359764L, MethodHandles.lookup().lookupClass()).a(248208798031493L);
   private static final long b;

   private q2() {
   }

   @NotNull
   public static EnumEntries E() {
      return w;
   }

   private static final q2[] C(long var0) {
      var0 = a ^ var0;
      q2[] aq2 = new q2[(int)b];
      aq2[0] = NONE;
      aq2[1] = DISABLE_CLICKS;
      aq2[2] = STRICT_NCP;
      aq2[3] = STRICT_NCP_2;
      aq2[4] = MATRIX_NCP;
      aq2[5] = LEGIT;
      return aq2;
   }

   static {
      long j1 = a ^ 11512682679974L;
      long k1 = j1 ^ 117397585052839L;
      if (xm.a<"m">(-3721557725254050915L, j1) == 0) {
         xm.a<"m">(106, -3709890674137036141L, j1);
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
      String s = "y\u00c4\u00ed;\u00fe0\u0016\u00a5bR\u00f3\u00d4\u00c8<ci\u0010)\u0006\u0089p\u00d2\u0082X\u00ecr\u00c0\u008f7\u008c0\u00b3\u0098\u0010\u000f\u00f8CF#\u00e1r\u00da\u00eb\u00ff\u0091(\u00ce\u0082j\u0000\b\u00db\u009d\u009d\u00b1\u008a\u00e4\u008d\u0007";
      int i1 = "y\u00c4\u00ed;\u00fe0\u0016\u00a5bR\u00f3\u00d4\u00c8<ci\u0010)\u0006\u0089p\u00d2\u0082X\u00ecr\u00c0\u008f7\u008c0\u00b3\u0098\u0010\u000f\u00f8CF#\u00e1r\u00da\u00eb\u00ff\u0091(\u00ce\u0082j\u0000\b\u00db\u009d\u009d\u00b1\u008a\u00e4\u008d\u0007"
         .length();
      char c0 = 16;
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
                     long j = -4982003413543672582L;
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
                     NONE = new q2();
                     DISABLE_CLICKS = new q2();
                     STRICT_NCP = new q2();
                     STRICT_NCP_2 = new q2();
                     MATRIX_NCP = new q2();
                     LEGIT = new q2();
                     d = C(k1);
                     w = EnumEntriesKt.enumEntries(d);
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

                  s = ")\u0006\u0089p\u00d2\u0082X\u00ec\u00baH#8{\u00beQ\u00dd\bO\u00bc\u00f7\u009b`\u00a7\u0002z";
                  i1 = ")\u0006\u0089p\u00d2\u0082X\u00ec\u00baH#8{\u00beQ\u00dd\bO\u00bc\u00f7\u009b`\u00a7\u0002z".length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   public static void F(int var0) {
      p = var0;
   }

   public static int V() {
      return p;
   }

   public static int q() {
      int i = V();

      try {
         return i == 0 ? 7 : 0;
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
