package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;

final class sg implements Runnable {
   public static final sg h;
   private static final long a = xf.a(1011545865198544564L, 1325226713225599054L, MethodHandles.lookup().lookupClass()).a(104402939670008L);
   private static final long b;

   sg() {
   }

   @Override
   public final void run() {
      long i = a ^ 57989216899087L;
      long j = i ^ 70077978596407L;
      long k = i ^ 81295725672435L;
      y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, (int)b, null, k);
      lz.l(j).swing(InteractionHand.MAIN_HAND);
   }

   static {
      long i = a ^ 73635958201248L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = -1325504220328543370L;
      byte[] abyte = cipher.doFinal(
         new byte[]{(byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k}
      );
      long l = (abyte[0] & 255L) << 56
         | (abyte[1] & 255L) << 48
         | (abyte[2] & 255L) << 40
         | (abyte[3] & 255L) << 32
         | (abyte[4] & 255L) << 24
         | (abyte[5] & 255L) << 16
         | (abyte[6] & 255L) << 8
         | abyte[7] & 255L;
      byte b0 = -1;
      b = l;
      h = new sg();
   }
}
