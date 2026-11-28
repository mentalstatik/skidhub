package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/dx.txt]
public final class dx {
   public static final int[] s;

   static {
      long l = xf.a(6554729820072904268L, 6038679979687759754L, MethodHandles.lookup().lookupClass()).a(113575195195784L) ^ 47995357086400L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(l << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = 6828354751373218724L;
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
      int[] aint = new int[uv.values().length];

      try {
         aint[uv.NORMAL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[uv.SILENT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[uv.INVENTORY_NORMAL.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[uv.INVENTORY_SILENT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[uv.NORMAL_FULL.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[uv.SILENT_FULL.ordinal()] = (int)i;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      s = aint;
   }
}
