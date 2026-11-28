package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class qo {
   private static String[] v;
   private static final long a = xf.a(-3553407742830433313L, 7077607590867621646L, MethodHandles.lookup().lookupClass()).a(113231741776023L);
   private static final long b;

   public static final boolean a(long param0, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qo.txt]
   }

   public static void u(String[] var0) {
      v = var0;
   }

   public static String[] g() {
      return v;
   }

   static {
      long k = a ^ 17188625698899L;
      if (xm.a<"m">(1675493272174320947L, k) == null) {
         xm.a<"m">(new String[4], 1704365377011050863L, k);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(k << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long j = -4609719091451104245L;
      byte[] abyte = cipher.doFinal(
         new byte[]{(byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j}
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
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
