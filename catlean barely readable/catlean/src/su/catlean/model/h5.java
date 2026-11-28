package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;

public final class h5 {
   @NotNull
   public static final h5 r;
   public static final int S;
   public static final int j;
   public static final int g;
   public static final int R;
   public static final int J;
   public static final int f = 0;

   private h5() {
   }

   static {
      long i = xf.a(3037468985311653675L, 3952468490047752921L, MethodHandles.lookup().lookupClass()).a(31179218487404L) ^ 39530321812135L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int jx = 1; jx < 8; jx++) {
         abyte2[jx] = (byte)(i << jx * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[5];
      int k = 0;
      String s = "\fR\u00be\u008f\u00180@\u00fb\tg\u00d1\u00cfq\u00c2\u00b6\u00bb\u00b5>\u001f\u0098C\u00e9\u00a0\u00ce";
      int l = "\fR\u00be\u008f\u00180@\u00fb\tg\u00d1\u00cfq\u00c2\u00b6\u00bb\u00b5>\u001f\u0098C\u00e9\u00a0\u00ce".length();
      byte b0 = 0;

      label23:
      while (true) {
         int l1 = b0;
         b0 += 8;
         byte[] abyte = s.substring(l1, b0).getBytes("ISO-8859-1");
         long[] along1 = along;
         l1 = k++;
         long j1 = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte b2 = -1;

         while (true) {
            long i1 = j1;
            byte[] abyte1 = cipher.doFinal(
               new byte[]{
                  (byte)(i1 >>> 56), (byte)(i1 >>> 48), (byte)(i1 >>> 40), (byte)(i1 >>> 32), (byte)(i1 >>> 24), (byte)(i1 >>> 16), (byte)(i1 >>> 8), (byte)i1
               }
            );
            long k1 = (abyte1[0] & 255L) << 56
               | (abyte1[1] & 255L) << 48
               | (abyte1[2] & 255L) << 40
               | (abyte1[3] & 255L) << 32
               | (abyte1[4] & 255L) << 24
               | (abyte1[5] & 255L) << 16
               | (abyte1[6] & 255L) << 8
               | abyte1[7] & 255L;
            switch (b2) {
               case 0:
                  along1[l1] = k1;
                  if (b0 >= l) {
                     g = (int)along[3];
                     J = (int)along[4];
                     j = (int)along[2];
                     S = (int)along[1];
                     R = (int)along[0];
                     r = new h5();
                     return;
                  }
                  break;
               default:
                  along1[l1] = k1;
                  if (b0 < l) {
                     continue label23;
                  }

                  s = "\u0004\u00a2\u001a\u00fbVa\u00f0\u00b7\u00fdM\u00df>\u0014\u008fU&";
                  l = "\u0004\u00a2\u001a\u00fbVa\u00f0\u00b7\u00fdM\u00df>\u0014\u008fU&".length();
                  b0 = 0;
            }

            byte b1 = b0;
            b0 += 8;
            abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
            along1 = along;
            l1 = k++;
            j1 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            b2 = 0;
         }
      }
   }
}
