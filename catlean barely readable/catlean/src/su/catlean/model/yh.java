package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/yh.txt]
public final class yh {
   public static final int[] K;
   public static final int[] H;

   static {
      long l = xf.a(-7447637073211160511L, -3248089202971630176L, MethodHandles.lookup().lookupClass()).a(70801929292588L) ^ 98019848425049L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(l << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = 5672348432866507898L;
      byte[] abyte = cipher.doFinal(
         new byte[]{(byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k}
      );
      long i1 = (abyte[0] & 255L) << 56
         | (abyte[1] & 255L) << 48
         | (abyte[2] & 255L) << 40
         | (abyte[3] & 255L) << 32
         | (abyte[4] & 255L) << 24
         | (abyte[5] & 255L) << 16
         | (abyte[6] & 255L) << 8
         | abyte[7] & 255L;
      byte b0 = -1;
      long i = i1;
      int[] aint = new int[ni.values().length];

      try {
         aint[ni.Rubberband.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         aint[ni.Items.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         aint[ni.MatrixOffGround.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[ni.Vanilla.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[ni.GRIM_NEW.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[ni.GrimOld.ordinal()] = (int)i;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      K = aint;
      aint = new int[qi.values().length];

      try {
         aint[qi.Custom.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[qi.Calc.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      H = aint;
   }
}
