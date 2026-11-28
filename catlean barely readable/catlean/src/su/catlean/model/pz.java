package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/pz.txt]
public final class pz {
   public static final int[] B;

   static {
      int[] aint = new int[f2.values().length];

      try {
         aint[f2.FRAME.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[f2.CLOSE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      B = aint;
   }
}
