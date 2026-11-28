package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/m0.txt]
public final class m0 {
   public static final int[] v;

   static {
      int[] aint = new int[sd.values().length];

      try {
         aint[sd.MATRIX.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[sd.DEFAULT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[sd.WATER_BUCKET.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[sd.MATRIX_2.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[sd.FT_FENCE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      v = aint;
   }
}
