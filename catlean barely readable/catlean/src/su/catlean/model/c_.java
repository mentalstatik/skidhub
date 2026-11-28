package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/c_.txt]
public final class c_ {
   public static final int[] g;

   static {
      int[] aint = new int[gu.values().length];

      try {
         aint[gu.SERVER.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[gu.CLIENT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[gu.PREDICT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      g = aint;
   }
}
