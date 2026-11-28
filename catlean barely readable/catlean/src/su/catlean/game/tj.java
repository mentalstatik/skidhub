package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.Direction;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/tj.txt]
public final class tj {
   public static final int[] R;
   public static final int[] I;

   static {
      long l = xf.a(-3450088077675129557L, 3329638704898266997L, MethodHandles.lookup().lookupClass()).a(129854926167654L) ^ 71960440762151L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(l << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = 1380280027632643132L;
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
      int[] aint = new int[iu.values().length];

      try {
         aint[iu.Normal.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         aint[iu.Silent.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         aint[iu.Alternative.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      R = aint;
      aint = new int[Direction.values().length];

      try {
         aint[Direction.DOWN.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[Direction.UP.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[Direction.NORTH.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[Direction.SOUTH.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[Direction.WEST.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[Direction.EAST.ordinal()] = (int)i;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      I = aint;
   }
}
