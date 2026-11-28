package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/f.txt]
public final class f {
   public static final int[] i;

   static {
      int[] aint = new int[u.values().length];

      try {
         aint[u.MODULES.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[u.WIDGETS.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      i = aint;
   }
}
