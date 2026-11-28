package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum vq {
   public static final vq Fade;
   public static final vq CubeOutline;
   public static final vq CubeFill;
   public static final vq CubeBoth;
   public static final vq Shader;
   public static final vq BLOOM;
   private static final vq[] q;
   private static final EnumEntries z;
   private static final long a = xf.a(4407296946679413507L, -2293654600955107329L, MethodHandles.lookup().lookupClass()).a(243017345200107L);
   private static final long b;

   private vq() {
   }

   @NotNull
   public static EnumEntries X() {
      return z;
   }

   private static final vq[] h(long var0) {
      var0 = a ^ var0;
      vq[] avq = new vq[(int)b];
      avq[0] = Fade;
      avq[1] = CubeOutline;
      avq[2] = CubeFill;
      avq[3] = CubeBoth;
      avq[4] = Shader;
      avq[5] = BLOOM;
      return avq;
   }

   static {
      long j1 = a ^ 72506245223008L;
      long k1 = j1 ^ 125351265233283L;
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
      String s = "l\u00c9\u00d9N\u008aAt\u0080PB\u008fd\u008d'\b1\bA\u009al@\u00eaV\u00b4\n\bL\u00d0\u00de\u00ebk-\\\u0097\u0010]\u00dc\u00998xN\u00c1\u00e1\u00cd\u00fa\u00e8\u00da\u00c1|L\u0010";
      int i1 = "l\u00c9\u00d9N\u008aAt\u0080PB\u008fd\u008d'\b1\bA\u009al@\u00eaV\u00b4\n\bL\u00d0\u00de\u00ebk-\\\u0097\u0010]\u00dc\u00998xN\u00c1\u00e1\u00cd\u00fa\u00e8\u00da\u00c1|L\u0010"
         .length();
      char c0 = 16;
      int l1 = -1;

      label37:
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
                     long j = -2154701034939358769L;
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
                     Fade = new vq();
                     CubeOutline = new vq();
                     CubeFill = new vq();
                     CubeBoth = new vq();
                     Shader = new vq();
                     BLOOM = new vq();
                     q = h(k1);
                     z = EnumEntriesKt.enumEntries(q);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = s.charAt(l1);
                     continue label37;
                  }

                  s = "\\9\u0084I\u00d2N}\u00b7Qtm\u0005\u00ff\u00c1\u0013\u00f4\b \u00e0\u00a1\u00d8\u0014t\u009a\u00cf";
                  i1 = "\\9\u0084I\u00d2N}\u00b7Qtm\u0005\u00ff\u00c1\u0013\u00f4\b \u00e0\u00a1\u00d8\u0014t\u009a\u00cf".length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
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
