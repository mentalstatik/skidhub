package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/nj.txt]
public final class nj {
   public static final int[] O;

   static {
      int[] aint = new int[gi.values().length];

      try {
         aint[gi.DISABLED.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[gi.ENABLED.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      O = aint;
   }
}
