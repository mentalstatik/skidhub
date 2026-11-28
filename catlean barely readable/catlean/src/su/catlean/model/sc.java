package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/sc.txt]
public final class sc {
   public static final int[] L;

   static {
      int[] aint = new int[kl.values().length];

      try {
         aint[kl.MIRROR.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[kl.DEFAULT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[kl.BLOOM.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[kl.DOUBLE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[kl.CAMOUFLAGE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      L = aint;
   }
}
