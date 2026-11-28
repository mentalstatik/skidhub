package dev.larp.addon.scan;

public interface NoiseEngine extends AutoCloseable {
   double[] accept(int var1, int[] var2, double[] var3, byte[][] var4);

   @Override
   void close();
}
