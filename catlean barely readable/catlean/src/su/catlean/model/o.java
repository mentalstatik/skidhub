package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/o.txt]
public final class o {
   public static final int[] J;

   static {
      long i1 = xf.a(-8745856546959866144L, -2401864878997679015L, MethodHandles.lookup().lookupClass()).a(252078531757971L) ^ 124448853488917L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte2[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[3];
      int j = 0;
      String s = "`\u00a4\u0007\u00c0\u00dcm\nq\u0082\u0082|\u00d1\u0081d\u00ff*Ri<iP\u0080\u00ec\u0018";
      int k = "`\u00a4\u0007\u00c0\u00dcm\nq\u0082\u0082|\u00d1\u0081d\u00ff*Ri<iP\u0080\u00ec\u0018".length();
      byte b0 = 0;

      do {
         int j1 = b0;
         b0 += 8;
         byte[] abyte = s.substring(j1, b0).getBytes("ISO-8859-1");
         j1 = j++;
         long l = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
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
         byte b1 = -1;
         along[j1] = k1;
      } while (b0 < k);

      int[] aint = new int[gx.values().length];

      try {
         aint[gx.FadeOut.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         aint[gx.Size.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         aint[gx.Otkisuli.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[gx.Insert.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[gx.Fall.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[gx.Rocket.ordinal()] = (int)along[0];
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[gx.Roll.ordinal()] = (int)along[1];
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[gx.Off.ordinal()] = (int)along[2];
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      J = aint;
   }
}
