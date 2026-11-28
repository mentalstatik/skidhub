package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/ez.txt]
public final class ez {
   public static final int[] x;

   static {
      int[] aint = new int[kz.values().length];

      try {
         aint[kz.CUSTOM.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[kz.SYNC.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[kz.SKY.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[kz.LIGHT_RGB.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[kz.RGB.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      x = aint;
   }
}
