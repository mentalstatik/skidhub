package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;

final class gv {
   private int B;
   private static final long a = xf.a(-2899079087014595391L, -4599103918680302810L, MethodHandles.lookup().lookupClass()).a(25246720329238L);
   private static final long b;

   public gv(int var1) {
      this.B = var1;
   }

   public gv(int var1, int var2, DefaultConstructorMarker var3, int var4, int var5) {
      long i = ((long)var4 << 32 | (long)var5 << 32 >>> 32) ^ a;
      if ((var2 & 1) != 0) {
         var1 = (int)b;
      }

      this(var1);
   }

   public final int L() {
      return this.B;
   }

   public final void z(int var1) {
      this.B = var1;
   }

   public gv(long var1) {
      var1 = a ^ var1;
      int i = (int)((var1 ^ 124077463584175L) >>> 32);
      int j = (int)((var1 ^ 124077463584175L) << 32 >>> 32);
      this(0, 1, null, i, j);
   }

   static {
      long i = a ^ 21864212950313L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      long k = -6154276217302529243L;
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
   }
}
