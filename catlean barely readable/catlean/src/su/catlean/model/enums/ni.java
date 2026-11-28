package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ni {
   public static final ni Rubberband;
   public static final ni Items;
   public static final ni MatrixOffGround;
   public static final ni Vanilla;
   public static final ni GrimOld;
   public static final ni GRIM_NEW;
   private static final ni[] w;
   private static final EnumEntries I;
   private static int[] N;
   private static final long a = xf.a(4263809567794026537L, 6053855491050682829L, MethodHandles.lookup().lookupClass()).a(253597583736821L);
   private static final long b;

   private ni() {
   }

   @NotNull
   public static EnumEntries U() {
      return I;
   }

   private static final ni[] L(char var0, int var1, int var2) {
      long i = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ a;
      ni[] ani = new ni[(int)b];
      ani[0] = Rubberband;
      ani[1] = Items;
      ani[2] = MatrixOffGround;
      ani[3] = Vanilla;
      ani[4] = GrimOld;
      ani[5] = GRIM_NEW;
      return ani;
   }

   static {
      long j1 = a ^ 23246751020237L;
      long l2 = j1 ^ 37859635330427L;
      int k1 = (int)((j1 ^ 37859635330427L) >>> 48);
      int l1 = (int)((j1 ^ 37859635330427L) << 16 >>> 32);
      int i2 = (int)(l2 << 48 >>> 48);
      if (xm.a<"m">(3332035806795018161L, j1) != null) {
         xm.a<"m">(new int[3], 3315233165218061009L, j1);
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
      String s = "\u008e\u008c\u000f%\u00e8\u00d0\u00d8\u000b\u00c7b\u00d5\u00f0\u00c7\u00b4\u001d\u008b\u0010/\u008b\u0013\u0097W(\u00bb\u0006p\u00fe\u0086cd\u0012bp\b\u009b*~\u009f\u00aa_\u00a0\u00e7\b\u00b2\u001bM\u00bf\u0004\u001d\u00d5x";
      int i1 = "\u008e\u008c\u000f%\u00e8\u00d0\u00d8\u000b\u00c7b\u00d5\u00f0\u00c7\u00b4\u001d\u008b\u0010/\u008b\u0013\u0097W(\u00bb\u0006p\u00fe\u0086cd\u0012bp\b\u009b*~\u009f\u00aa_\u00a0\u00e7\b\u00b2\u001bM\u00bf\u0004\u001d\u00d5x"
         .length();
      char c0 = 16;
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
                     long j = 7833537153044549198L;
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
                     Rubberband = new ni();
                     Items = new ni();
                     MatrixOffGround = new ni();
                     Vanilla = new ni();
                     GrimOld = new ni();
                     GRIM_NEW = new ni();
                     w = L((char)k1, l1, i2);
                     I = EnumEntriesKt.enumEntries(w);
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

                  s = "\u00b1O,\u007f|\u00d2\u00aci\u00b0\u00851m\u00d9\u00886\u00c1\b\u0000\u0080u\u00f2\u00a8\u0015$N";
                  i1 = "\u00b1O,\u007f|\u00d2\u00aci\u00b0\u00851m\u00d9\u00886\u00c1\b\u0000\u0080u\u00f2\u00a8\u0015$N".length();
                  c0 = 16;
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
      }
   }

   public static void v(int[] var0) {
      N = var0;
   }

   public static int[] V() {
      return N;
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
