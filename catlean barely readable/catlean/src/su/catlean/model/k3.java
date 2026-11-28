package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/k3.txt]
public final class k3 {
   public static final int[] Y;
   public static final int[] C;

   static {
      int[] aint = new int[c5.values().length];

      try {
         aint[c5.NCP.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[c5.CUSTOM.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      Y = aint;
      aint = new int[h8.values().length];

      try {
         aint[h8.OLD.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[h8.NORMAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[h8.NEW.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[h8.STRICT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      C = aint;
   }
}
