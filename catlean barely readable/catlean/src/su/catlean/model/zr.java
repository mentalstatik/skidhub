package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArrayDeque;
import org.jetbrains.annotations.NotNull;

public final class zr {
   @NotNull
   public static final zr P;
   @NotNull
   private static final ArrayDeque v;
   private static int W;
   private static final long a = xf.a(2977274605669805824L, 2766135405874244962L, MethodHandles.lookup().lookupClass()).a(11642980801309L);
   private static final long b;

   private zr() {
   }

   public final int a() {
      return W;
   }

   public final void U(int param1, int param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zr.txt]
   }

   static {
      long i = a ^ 79190173228945L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = 5739305372543036698L;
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
      P = new zr();
      v = new ArrayDeque();
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
