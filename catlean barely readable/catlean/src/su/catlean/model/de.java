package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/de.txt]
public final class de {
   public static final int[] c;

   static {
      int[] aint = new int[yc.values().length];

      try {
         aint[yc.VANILLA.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[yc.SEQUENTIAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[yc.GRIM.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      c = aint;
   }
}
