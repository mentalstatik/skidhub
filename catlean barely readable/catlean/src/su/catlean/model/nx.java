package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/nx.txt]
public final class nx {
   public static final int[] a;

   static {
      int[] aint = new int[oc.values().length];

      try {
         aint[oc.FOV.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[oc.HEALTH.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[oc.DISTANCE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      a = aint;
   }
}
