package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/fl.txt]
public final class fl {
   public static final int[] g;

   static {
      int[] aint = new int[d6.values().length];

      try {
         aint[d6.KIT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[d6.BACK.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[d6.HOME.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[d6.CUSTOM.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      g = aint;
   }
}
