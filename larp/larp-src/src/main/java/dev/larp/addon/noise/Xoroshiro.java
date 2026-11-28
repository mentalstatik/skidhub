package dev.larp.addon.noise;

public final class Xoroshiro {
   private long lo;
   private long hi;

   public Xoroshiro(long var1, long var3) {
      this.lo = var1;
      this.hi = var3;
      if ((var1 | var3) == 0L) {
         this.lo = -7046029254386353131L;
         this.hi = 7640891576956012809L;
      }
   }

   public static long mix(long var0) {
      long var21 = var0 >>> 30;
      long var37 = (var0 ^ var21) * -4658895280553007687L;
      long var39 = (var37 ^ var37 >>> 27) * -7723592293110705685L;
      return var39 ^ var39 >>> 31;
   }

   public double nextDouble() {
      return (this.nextLong() >>> 11) * 1.110223E-16F;
   }

   public int nextInt(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException();
      } else {
         long var7 = Integer.toUnsignedLong((int)this.nextLong()) * var1;
         long var9 = var7 & 4294967295L;
         if (var9 < var1) {
            for (int var31 = Integer.remainderUnsigned(-var1, var1); var9 < var31; var9 = var7 & 4294967295L) {
               var7 = Integer.toUnsignedLong((int)this.nextLong()) * var1;
            }
         }

         return (int)(var7 >> 32);
      }
   }

   public long nextLong() {
      long var8 = this.lo;
      long var10 = this.hi;
      long var10000 = Long.rotateLeft(var8 + var10, 17) + var8;
      long var57 = var10 ^ var8;
      long var39 = Long.rotateLeft(var8, 49) ^ var57 ^ var57 << 21;
      this.lo = var39;
      long var43 = Long.rotateLeft(var57, 28);
      this.hi = var43;
      return var10000;
   }

   public static Xoroshiro fromSeed(long var0) {
      long var8 = var0 ^ 7640891576956012809L;
      long var10000 = var8 + -7046029254386353131L;
      long var23 = mix(var8);
      long var25 = mix(var10000);
      return new Xoroshiro(var23, var25);
   }

   static {
      byte[] var10000 = new byte[]{53, 24, 9, 54, 51, 2};
   }
}
