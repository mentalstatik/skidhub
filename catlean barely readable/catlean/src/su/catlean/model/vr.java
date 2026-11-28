package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/vr.txt]
public final class vr {
   public static final int[] l;

   static {
      int[] aint = new int[vs.values().length];

      try {
         aint[vs.New.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[vs.Motion.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[vs.Old.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      l = aint;
   }
}
