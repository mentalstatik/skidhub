package su.catlean.model;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/mx.txt]
public final class mx {
   public static final int[] f;
   public static final int[] F;
   public static final int[] a;

   static {
      int[] aint = new int[ds.values().length];

      try {
         aint[ds.COMETS.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         aint[ds.SELECTION.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      f = aint;
      aint = new int[vv.values().length];

      try {
         aint[vv.INVENTORY.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[vv.SILENT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[vv.NORMAL.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      F = aint;
      aint = new int[td.values().length];

      try {
         aint[td.AUTO.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[td.CUSTOM.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[td.OFF.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      a = aint;
   }
}
