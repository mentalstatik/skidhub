package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum th {
   public static final th STRICT_STRAFE;
   public static final th MATRIX;
   public static final th NCP;
   public static final th GRIM_ENTITY;
   public static final th FIREWORK;
   public static final th OLD_MATRIX;
   private static final th[] W;
   private static final EnumEntries s;
   private static final long a = xf.a(-6766296123137204450L, 5110772634589285982L, MethodHandles.lookup().lookupClass()).a(54475661528876L);
   private static final long b;

   private th() {
   }

   @NotNull
   public static EnumEntries Q() {
      return s;
   }

   private static final th[] t(long var0) {
      var0 = a ^ var0;
      th[] ath = new th[(int)b];
      ath[0] = STRICT_STRAFE;
      ath[1] = MATRIX;
      ath[2] = NCP;
      ath[3] = GRIM_ENTITY;
      ath[4] = FIREWORK;
      ath[5] = OLD_MATRIX;
      return ath;
   }

   static {
      long j1 = a ^ 92270264793808L;
      long k1 = j1 ^ 127521146806047L;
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
      String sx = "FcY\u0086\u00b5\u00c4\u00aa%\u0010R\u00b6)[\u00c3\u009c\u00f1 z\"\u00ff\u0015T6iw\bx\u0086`K8\u001e\u00a0*\u0010\u00ed\u009aK\u00ab\u0088J\u00ff\u00c0\u00de\u0084\u0094O\u00ea\u00c0o\u00ed";
      int i1 = "FcY\u0086\u00b5\u00c4\u00aa%\u0010R\u00b6)[\u00c3\u009c\u00f1 z\"\u00ff\u0015T6iw\bx\u0086`K8\u001e\u00a0*\u0010\u00ed\u009aK\u00ab\u0088J\u00ff\u00c0\u00de\u0084\u0094O\u00ea\u00c0o\u00ed"
         .length();
      char c0 = '\b';
      int l1 = -1;

      label37:
      while (true) {
         String s1 = sx.substring(++l1, l1 + c0);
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
                     long j = -4015115827953229341L;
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
                     STRICT_STRAFE = new th();
                     MATRIX = new th();
                     NCP = new th();
                     GRIM_ENTITY = new th();
                     FIREWORK = new th();
                     OLD_MATRIX = new th();
                     W = t(k1);
                     s = EnumEntriesKt.enumEntries(W);
                     return;
                  }

                  c0 = sx.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = sx.charAt(l1);
                     continue label37;
                  }

                  sx = "*\u00b0\u00f6\u009e*>\u0019\u009e\u0004\u008e\u00f8\u009bn\u00e2\u00fb^\u0010\u00b0\u001eZ\u00ac\u009f\u0092\u0080\u008aW\u00e4\u000e\u00c4\u0012X\u00ffw";
                  i1 = "*\u00b0\u00f6\u009e*>\u0019\u009e\u0004\u008e\u00f8\u009bn\u00e2\u00fb^\u0010\u00b0\u001eZ\u00ac\u009f\u0092\u0080\u008aW\u00e4\u000e\u00c4\u0012X\u00ffw"
                     .length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = sx.substring(++l1, l1 + c0);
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
