package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.Direction;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/yj.txt]
public final class yj {
   public static final int[] c;
   private static int m;

   static {
      long l = xf.a(6342136786727715091L, 2165027030216228506L, MethodHandles.lookup().lookupClass()).a(123388667683941L) ^ 139033542209305L;
      if (xm.a<"m">(-3697549588775516999L, l) == 0) {
         xm.a<"m">(115, -3638047496173309386L, l);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(l << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = 348011795085454331L;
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
      int[] aint = new int[Direction.values().length];

      try {
         aint[Direction.NORTH.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[Direction.SOUTH.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[Direction.EAST.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[Direction.WEST.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[Direction.UP.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[Direction.DOWN.ordinal()] = (int)i;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      c = aint;
   }

   public static void O(int var0) {
      m = var0;
   }

   public static int Q() {
      return m;
   }

   public static int L() {
      int i = Q();

      try {
         return i == 0 ? 112 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
