package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/vz.txt]
public final class vz {
   public static final int[] a;
   private static int[] o;

   static {
      long i1 = xf.a(4806434106587370099L, 5487681500902177861L, MethodHandles.lookup().lookupClass()).a(131741057767124L) ^ 81525682125862L;
      if (xm.a<"m">(-3249356830444894970L, i1) == null) {
         xm.a<"m">(new int[3], -3186386866634232095L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte2[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[6];
      int j = 0;
      String s = "\u00df~\u001a\u00cb\u0007e\u00e3Y\":\u0006\u008e\u00c3B\r|p6\u00aa=\u009e\u00a9\u00b9\u00b3\u00ab#\u00de\u0082\u00ba[\u001fk";
      int k = "\u00df~\u001a\u00cb\u0007e\u00e3Y\":\u0006\u008e\u00c3B\r|p6\u00aa=\u009e\u00a9\u00b9\u00b3\u00ab#\u00de\u0082\u00ba[\u001fk".length();
      byte b0 = 0;

      label97:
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
                     int[] aint = new int[fi.values().length];

                     try {
                        aint[fi.Default.ordinal()] = 1;
                     } catch (NoSuchFieldError nosuchfielderror10) {
                     }

                     try {
                        aint[fi.Bonk.ordinal()] = 2;
                     } catch (NoSuchFieldError nosuchfielderror9) {
                     }

                     try {
                        aint[fi.Rubber.ordinal()] = 3;
                     } catch (NoSuchFieldError nosuchfielderror8) {
                     }

                     try {
                        aint[fi.Flip.ordinal()] = 4;
                     } catch (NoSuchFieldError nosuchfielderror7) {
                     }

                     try {
                        aint[fi.Snap.ordinal()] = 5;
                     } catch (NoSuchFieldError nosuchfielderror6) {
                     }

                     try {
                        aint[fi.Hook.ordinal()] = (int)along[5];
                     } catch (NoSuchFieldError nosuchfielderror5) {
                     }

                     try {
                        aint[fi.Swipe.ordinal()] = (int)along[1];
                     } catch (NoSuchFieldError nosuchfielderror4) {
                     }

                     try {
                        aint[fi.Tap.ordinal()] = (int)along[3];
                     } catch (NoSuchFieldError nosuchfielderror3) {
                     }

                     try {
                        aint[fi.Inject.ordinal()] = (int)along[0];
                     } catch (NoSuchFieldError nosuchfielderror2) {
                     }

                     try {
                        aint[fi.Slap.ordinal()] = (int)along[4];
                     } catch (NoSuchFieldError nosuchfielderror1) {
                     }

                     try {
                        aint[fi.Akrien.ordinal()] = (int)along[2];
                     } catch (NoSuchFieldError nosuchfielderror) {
                     }

                     a = aint;
                     return;
                  }
                  break;
               default:
                  along1[l1] = k1;
                  if (b0 < k) {
                     continue label97;
                  }

                  s = "\u00bbKGo\u00d8G{\u00b8\u008a\u0093\u00ae\u00b1\u0086\u0002=\u0081";
                  k = "\u00bbKGo\u00d8G{\u00b8\u008a\u0093\u00ae\u00b1\u0086\u0002=\u0081".length();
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

   public static void D(int[] var0) {
      o = var0;
   }

   public static int[] w() {
      return o;
   }
}
