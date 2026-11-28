package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;

final class qt implements Runnable {
   public static final qt C;
   private static final long a = xf.a(-5986195940712073498L, 6628463847776560297L, MethodHandles.lookup().lookupClass()).a(84998257636200L);
   private static final long b;

   qt() {
   }

   @Override
   public final void run() {
      long i = a ^ 15431015215419L;
      long j = i ^ 3982332691089L;
      long k = i ^ 129550614421845L;
      y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, (int)b, null, k);
      lz.l(j).swing(InteractionHand.MAIN_HAND);
      AutoFish.U().l();
   }

   static {
      long i = a ^ 18813457312895L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = 3151597962331346795L;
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
      C = new qt();
   }
}
