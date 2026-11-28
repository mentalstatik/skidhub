package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/km.txt]
public final class km {
   public static final int[] U;

   static {
      long i1 = xf.a(-825412990309646284L, 8648578010564065658L, MethodHandles.lookup().lookupClass()).a(151976880057743L) ^ 132635323206526L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte2[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[4];
      int j = 0;
      String s = "\u001e\u00bf\u00f5\u00b8\u001c\u00ffC6mS_\u0013C\u00ef\u0095\u00d6";
      int k = "\u001e\u00bf\u00f5\u00b8\u001c\u00ffC6mS_\u0013C\u00ef\u0095\u00d6".length();
      byte b0 = 0;

      label81:
      while (true) {
         int l1 = b0;
         b0 += 8;
         byte[] abyte = s.substring(l1, b0).getBytes("ISO-8859-1");
         long[] along1 = along;
         l1 = j++;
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
            long l = j1;
            byte[] abyte1 = cipher.doFinal(
               new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l}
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
                  if (b0 >= k) {
                     int[] aint = new int[yp.values().length];

                     try {
                        aint[yp.Static.ordinal()] = 1;
                     } catch (NoSuchFieldError nosuchfielderror8) {
                     }

                     try {
                        aint[yp.Decrease.ordinal()] = 2;
                     } catch (NoSuchFieldError nosuchfielderror7) {
                     }

                     try {
                        aint[yp.Fade.ordinal()] = 3;
                     } catch (NoSuchFieldError nosuchfielderror6) {
                     }

                     try {
                        aint[yp.FILL.ordinal()] = 4;
                     } catch (NoSuchFieldError nosuchfielderror5) {
                     }

                     try {
                        aint[yp.Flash.ordinal()] = 5;
                     } catch (NoSuchFieldError nosuchfielderror4) {
                     }

                     try {
                        aint[yp.Grow.ordinal()] = (int)along[3];
                     } catch (NoSuchFieldError nosuchfielderror3) {
                     }

                     try {
                        aint[yp.TNT.ordinal()] = (int)along[0];
                     } catch (NoSuchFieldError nosuchfielderror2) {
                     }

                     try {
                        aint[yp.Pull.ordinal()] = (int)along[2];
                     } catch (NoSuchFieldError nosuchfielderror1) {
                     }

                     try {
                        aint[yp.Hover.ordinal()] = (int)along[1];
                     } catch (NoSuchFieldError nosuchfielderror) {
                     }

                     U = aint;
                     return;
                  }
                  break;
               default:
                  along1[l1] = k1;
                  if (b0 < k) {
                     continue label81;
                  }

                  s = "g9\u00e4\u00e3\u0095\u00d9\"|\u00bc<Zc=\u00f6|\u00b2";
                  k = "g9\u00e4\u00e3\u0095\u00d9\"|\u00bc<Zc=\u00f6|\u00b2".length();
                  b0 = 0;
            }

            byte b1 = b0;
            b0 += 8;
            abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
            along1 = along;
            l1 = j++;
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
