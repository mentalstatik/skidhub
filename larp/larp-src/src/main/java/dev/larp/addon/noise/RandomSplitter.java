package dev.larp.addon.noise;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public final class RandomSplitter {
   private final long lo;
   private final long hi;

   public RandomSplitter(long var1, long var3) {
      this.lo = var1;
      this.hi = var3;
   }

   public static RandomSplitter forkPositional(Xoroshiro var0) {
      long var4 = var0.nextLong();
      long var6 = var0.nextLong();
      return new RandomSplitter(var4, var6);
   }

   private static byte[] md5(String var0) {
      try {
         MessageDigest var10000 = MessageDigest.getInstance("MD5");
         Charset var3x = StandardCharsets.UTF_8;
         return var10000.digest(var0.getBytes(var3x));
      } catch (Exception var31) {
         throw new RuntimeException(var31);
      }
   }

   private static long bl(byte[] var0, int var1) {
      long var8 = 0L;

      for (int var10 = 0; var10 < 8; var10++) {
         long var10000 = var8 << 8;
         int var27 = var1 + var10;
         var8 = var10000 | var0[var27] & 255L;
      }

      return var8;
   }

   public static RandomSplitter forSeed(long var0) {
      Xoroshiro var7 = Xoroshiro.fromSeed(var0);
      long var9 = var7.nextLong();
      long var11 = var7.nextLong();
      return new RandomSplitter(var9, var11);
   }

   public Xoroshiro fromHashOf(String var1) {
      byte[] var9 = md5(var1);
      long var13 = bl(var9, 0) ^ this.lo;
      long var20 = bl(var9, 8) ^ this.hi;
      return new Xoroshiro(var13, var20);
   }
}
