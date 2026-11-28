package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.SplashOverlayEvent;
import su.catlean.game.z;

public final class zc {
   @NotNull
   public static final zc g;
   @NotNull
   private static final z r;
   @NotNull
   private static final ch E;

   private zc() {
   }

   @Flow
   private final void s(SplashOverlayEvent var1) {
   }

   static {
      long i2 = xf.a(948942927656808774L, -3274759015179035398L, MethodHandles.lookup().lookupClass()).a(278494839162653L) ^ 97256242707260L;
      long j2 = i2 ^ 67570284307276L;
      long k2 = i2 ^ 89062148665299L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(i2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      byte[] abyte3 = cipher2.doFinal("\u00dc\u00dc^\u00d5Y\u00e1\u00aa\u00e0".getBytes("ISO-8859-1"));
      String s2 = a(abyte3).intern();
      int i3 = -1;
      String s1 = s2;
      Cipher cipher1;
      cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte4 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte4[l] = (byte)(i2 << l * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      long[] along = new long[2];
      int i1 = 0;
      String s = "]\u0089\u00a4\u00b5\u00a7\u00d3)K\n\u00b0B\u00b4\u00de\rj@";
      int j1 = "]\u0089\u00a4\u00b5\u00a7\u00d3)K\n\u00b0B\u00b4\u00de\rj@".length();
      byte b0 = 0;

      do {
         i3 = b0;
         b0 += 8;
         byte[] abyte1 = s.substring(i3, b0).getBytes("ISO-8859-1");
         i3 = i1++;
         long k1 = (abyte1[0] & 255L) << 56
            | (abyte1[1] & 255L) << 48
            | (abyte1[2] & 255L) << 40
            | (abyte1[3] & 255L) << 32
            | (abyte1[4] & 255L) << 24
            | (abyte1[5] & 255L) << 16
            | (abyte1[6] & 255L) << 8
            | abyte1[7] & 255L;
         byte[] abyte2 = cipher1.doFinal(
            new byte[]{
               (byte)(k1 >>> 56), (byte)(k1 >>> 48), (byte)(k1 >>> 40), (byte)(k1 >>> 32), (byte)(k1 >>> 24), (byte)(k1 >>> 16), (byte)(k1 >>> 8), (byte)k1
            }
         );
         long j3 = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         byte b2 = -1;
         along[i3] = j3;
      } while (b0 < j1);

      Cipher cipher;
      cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte4 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte4[j] = (byte)(i2 << j * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      long k = 9086053754686234549L;
      byte[] abyte = cipher.doFinal(
         new byte[]{(byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k}
      );
      long l2 = (abyte[0] & 255L) << 56
         | (abyte[1] & 255L) << 48
         | (abyte[2] & 255L) << 40
         | (abyte[3] & 255L) << 32
         | (abyte[4] & 255L) << 24
         | (abyte[5] & 255L) << 16
         | (abyte[6] & 255L) << 8
         | abyte[7] & 255L;
      byte b1 = -1;
      long i = l2;
      g = new zc();
      r = new z(s1, j2, (int)along[1], (int)along[0]);
      E = new ch(k2, yr.OUT_QUINT, i);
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
