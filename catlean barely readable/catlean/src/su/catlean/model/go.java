package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/go.txt]
public final class go {
   public static final int[] N;
   public static final int[] u;

   static {
      int[] aint = new int[d7.values().length];

      try {
         aint[d7.SINE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         aint[d7.ROAMING.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         aint[d7.DRUNK_SINE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         aint[d7.RANDOM.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         aint[d7.NONE.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      N = aint;
      aint = new int[fw.values().length];

      try {
         aint[fw.CENTER.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[fw.EYES.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[fw.ROAMING.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[fw.RUST.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[fw.CLOSEST.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      u = aint;
   }
}
